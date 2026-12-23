#!/usr/bin/env bash

function greet() {
  echo "Bonjour depuis feature A et B!"
}

if [[ "${BASH_SOURCE[0]}" == "${0}" ]]; then
  greet
fi
