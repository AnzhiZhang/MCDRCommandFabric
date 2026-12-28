import json
import tomllib
from pathlib import Path

with Path("neoforge/stonecutter.properties.toml").open("rb") as f:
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
