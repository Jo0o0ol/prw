FROM eclipse-temurin:17-jdk

RUN apt-get update && \
    apt-get install -y \
    libxext6 \
    libxrender1 \
    libxtst6 \
    libxi6 && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY CalcGUI.java .

RUN javac CalcGUI.java

CMD ["java","CalcGUI"]