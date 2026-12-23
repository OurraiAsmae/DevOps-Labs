#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${SCRIPT_DIR}/hello.sh"

out_hello="$(say_message hello)"
out_goodbye="$(say_message goodbye)"

echo "Test hello   : ${out_hello}"
echo "Test goodbye : ${out_goodbye}"

[[ "${out_hello}" == "Bonjour du Lab – version Hello" ]]
[[ "${out_goodbye}" == "Au revoir du Lab – version Goodbye" ]]
echo "ALL TESTS PASSED"
