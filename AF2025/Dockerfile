FROM maven:3.9.6-eclipse-temurin-17

WORKDIR /usr/src/af2025

# Install Chrome dependencies and tools
RUN apt-get update && apt-get install -y \
    gnupg2 curl unzip wget \
    ca-certificates fonts-liberation libappindicator3-1 libasound2 libatk-bridge2.0-0 \
    libatk1.0-0 libcups2 libdbus-1-3 libgdk-pixbuf2.0-0 libnspr4 libnss3 \
    libx11-xcb1 libxcomposite1 libxdamage1 libxrandr2 libxss1 xdg-utils \
    --no-install-recommends

# Add Chrome signing key and repo
RUN curl -fsSL https://dl.google.com/linux/linux_signing_key.pub | gpg --dearmor -o /usr/share/keyrings/google-chrome.gpg && \
    echo "deb [arch=amd64 signed-by=/usr/share/keyrings/google-chrome.gpg] http://dl.google.com/linux/chrome/deb/ stable main" > /etc/apt/sources.list.d/google-chrome.list && \
    apt-get update && \
    apt-get install -y google-chrome-stable && \
    rm -rf /var/lib/apt/lists/*

# Let WebDriverManager find Chrome
ENV CHROME_BIN=/usr/bin/google-chrome

# Copy project into container
COPY . .

# Run tests
CMD ["mvn", "clean", "test", "-DsuiteXmlFile=testng.xml"]
