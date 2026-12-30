# Compile the project
echo "Compiling the project..."
mvn clean install

# Launch Java application using Maven
echo "Running the game..."
mvn compile exec:java -Dexec.mainClass="com.mubinulhaque.App"