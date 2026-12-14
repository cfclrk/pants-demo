import sys

import httpx

from py_demo import main


def fake_ifconfig(_request: httpx.Request) -> httpx.Response:
    return httpx.Response(200, text="1.1.1.1\n")


def test_main():
    client = httpx.Client(transport=httpx.MockTransport(fake_ifconfig))
    expected_version = f"{sys.version_info.major}.{sys.version_info.minor}"
    assert main.main({"foo": "bar"}, ip_client=client) == {
        "cli_opts": {"foo": "bar"},
        "python_version": expected_version,
        "data_from_file": "This is some text",
        "public_ip": "1.1.1.1",
    }
