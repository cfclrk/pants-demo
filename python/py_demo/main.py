import sys
from importlib import resources

import httpx

from py_demo import data_files


def get_ip_address(client: httpx.Client) -> str:
    response = client.get("https://checkip.amazonaws.com")
    response.raise_for_status()
    return response.text.strip()


def main(opts: dict, ip_client: httpx.Client | None = None) -> dict:
    """Run this program with the given options."""
    if ip_client is None:
        with httpx.Client(timeout=10) as ip_client:
            ip = get_ip_address(ip_client)
    else:
        ip = get_ip_address(ip_client)

    python_version = f"{sys.version_info.major}.{sys.version_info.minor}"
    data_from_file = resources.read_text(data_files, "some_data.txt").strip()
    return {
        "cli_opts": opts,
        "python_version": python_version,
        "data_from_file": data_from_file,
        "public_ip": ip,
    }
