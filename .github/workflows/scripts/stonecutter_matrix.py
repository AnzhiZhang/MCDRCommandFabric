import json
import sys
import tomllib
from pathlib import Path

if len(sys.argv) != 2:
    raise SystemExit("usage: stonecutter_matrix.py <component>")

with (Path(sys.argv[1]) / "stonecutter.properties.toml").open("rb") as f:
    data = tomllib.load(f)

version = data["mod"]["version"]
include = []

for target, section in data.items():
    if not isinstance(section, dict):
        continue
    mod = section.get("mod")
    if not isinstance(mod, dict) or "mc_compat" not in mod:
        continue
    releases = mod.get("mc_releases", [])
    if not isinstance(releases, list):
        continue
    include.append(
        {
            "target": target,
            "version": version,
            "game_versions": "\n".join(str(version) for version in releases),
        }
    )

print(f"version={version}")
print("matrix=" + json.dumps({"include": include}))
