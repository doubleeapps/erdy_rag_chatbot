# **Kotlin Chatbot**

## Table of Contents

1. [Description](#description)
2. [Prerequisites](#prerequisites)
3. [Installation Instructions](#installation-instructions)
4. [Usage](#usage)

## Description

This project is a Kotlin example application that demonstrates a model implementation on local LM Studio and RAG process to extract result from Pdf file

Models used locally:
- `mistral-7b-instruct-v0.2` for generation
- `qwen3-embedding-0.6b` for embeddings

Another tools used:
- [LangChain](https://www.langchain.com/) for chaining LLM + Retriever using version 0.36.0
- [Qdrant](https://qdrant.tech/) for local vector storage

## Prerequisites

The project prerequisites is as stated follow:

- LM Studio v0.3.30 installed in local
- Qdrant v1.7.3 installed in local
- Kotlin version 2.2.0

## Installation Instructions

To set up this on your local machine:

1. Install LM Studio on your local, then download model Mistral 7B Instruct v0.2 and Qwen3 Embedding 0.6B
2. Run on your local
3. Install Qdrant in your local this is your local vector storage to store embedding result


## Usage

After the application is running:

Run the project in your local, it should show an option to choose. First option is the result from the model, Second option is based on the document on storage using RAG method

Default Setting
CHUNK_SIZE = 500
CHUNK_OVERLAP = 100
LLM_MODEL = "mistral-7b-instruct-v0.2"