#!/usr/bin/env bash

function say_message() {
  case "${1:-hello}" in
    hello)
      echo "Bonjour du Lab – version Hello"
      ;;
    goodbye)
      echo "Au revoir du Lab – version Goodbye"
      ;;
    *)
      echo "Usage: say_message [hello|goodbye]"
      return 1
      ;;
  esac
}

if [[ "${BASH_SOURCE[0]}" == "${0}" ]]; then
  say_message "${1:-hello}"
fi
