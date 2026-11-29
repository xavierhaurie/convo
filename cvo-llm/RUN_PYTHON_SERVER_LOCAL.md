cd D:\projects\convo\cvo-llm
python -m pip install -e .
python -m uvicorn main:app --host 127.0.0.1 --port 8000 --reload
