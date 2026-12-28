import json
import re
import sys
import tomllib
from pathlib import Path

configs = json.loads(Path(".github/platforms.json").read_text())


def read_version(spec):
    path = Path(spec["path"])
    if spec["source"] == "toml":
        with path.open("rb") as f:
            data = tomllib.load(f)
        value = data
        for key in spec["key"].split("."):
            value = value[key]
        return str(value)
    if spec["source"] == "properties":
        for line in path.read_text().splitlines():
            if line.startswith(spec["key"] + "="):
                return line.split("=", 1)[1].strip()
        raise KeyError(spec["key"])
    if spec["source"] == "gradle-kts":
        match = re.search(r'^version = "([^"]+)"', path.read_text(), re.M)
        if match is None:
            raise ValueError("version not found in " + spec["path"])
        return match.group(1)
    raise ValueError("unknown version source: " + spec["source"])


def read_targets(spec):
    if not isinstance(spec, dict):
        return [dict(target) | {"game_versions": list(target["game_versions"])} for target in spec]
    with Path(spec["path"]).open("rb") as f:
        data = tomllib.load(f)
    targets = []
    for target, section in data.items():
        if not isinstance(section, dict):
            continue
        mod = section.get("mod")
        if not isinstance(mod, dict) or "mc_compat" not in mod:
            continue
        releases = mod.get("mc_releases", [])
        if not isinstance(releases, list):
            continue
        targets.append(
            {
                "target": target,
                "game_versions": [str(version) for version in releases],
            }
        )
    return targets


def build_entries(platform, config):
    version = read_version(config["version"])
    entries = []
    for target in read_targets(config["targets"]):
        values = {"version": version, "target": target["target"]}
        entries.append(
            {
                "platform": platform,
                "version": version,
                "target": target["target"],
                "java": target.get("java", config["java"]),
                "directory": config["directory"],
                "command": config["command"].format(**values),
                "file": config["jar"].format(**values),
                "game_versions": "\n".join(target["game_versions"]),
                "modrinth_id": config["modrinth_id"],
                "curseforge_id": config["curseforge_id"],
            }
        )
    return entries


if len(sys.argv) >= 2 and sys.argv[1] == "--paths-released":
    raw = sys.argv[2] if len(sys.argv) > 2 else "[]"
    released = json.loads(raw) if raw.strip() else []
    released_set = {str(item) for item in released if isinstance(item, str)}
    include = []
    for platform, config in configs.items():
        if platform in released_set:
            include.extend(build_entries(platform, config))
    print("has_releases=" + ("true" if include else "false"))
    print("matrix=" + json.dumps({"include": include}))
else:
    if len(sys.argv) != 2:
        raise SystemExit("usage: platform_matrix.py <platform|--paths-released JSON>")
    platform = sys.argv[1]
    config = configs[platform]
    version = read_version(config["version"])
    entries = build_entries(platform, config)
    print(f"version={version}")
    print(f"modrinth_id={config['modrinth_id']}")
    print(f"curseforge_id={config['curseforge_id']}")
    print("matrix=" + json.dumps({"include": entries}))
