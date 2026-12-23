from flask import Flask
import os

app = Flask(__name__)


@app.route('/')
def hello_world():
    version = os.environ.get('APP_VERSION', '1.0')
    return f'Hello, Docker Optimisé! Version {version}'


@app.route('/health')
def health_check():
    return 'OK', 200


if __name__ == '__main__':
    port = int(os.environ.get('PORT', 5000))
    app.run(host='0.0.0.0', port=port)