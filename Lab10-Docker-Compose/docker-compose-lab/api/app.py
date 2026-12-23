from flask import Flask, jsonify
import os
import psycopg2

app = Flask(__name__)


@app.route('/')
def index():
    return jsonify({"message": "Hello from the API container!"})


@app.route('/hello')
def hello():
    return jsonify({"message": "Hello from updated API!"})


@app.route('/data')
def data():
    conn = psycopg2.connect(
        host=os.getenv('DB_HOST', 'db'),
        database=os.getenv('POSTGRES_DB', 'postgres'),
        user=os.getenv('POSTGRES_USER', 'postgres'),
        password=os.getenv('POSTGRES_PASSWORD', 'secret')
    )
    cur = conn.cursor()
    cur.execute('SELECT version();')
    version = cur.fetchone()
    cur.close()
    conn.close()
    return jsonify({"postgres_version": version[0]})


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
