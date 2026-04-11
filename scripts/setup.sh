#!/bin/bash

set -e

echo "🚀 Template setup starting..."

# Detect OS for sed compatibility
if [[ "$OSTYPE" == "darwin"* ]]; then
  SED_CMD="sed -i ''"
else
  SED_CMD="sed -i"
fi

# Input
read -p "📦 Project name (e.g. my-service): " PROJECT_NAME
read -p "📛 Base package (e.g. com.example.myservice): " BASE_PACKAGE

# Defaults (from template)
OLD_NAME="hamlet"
OLD_PACKAGE="com.lucienvirecourt.hamlet"

OLD_PACKAGE_PATH=$(echo "$OLD_PACKAGE" | tr '.' '/')
NEW_PACKAGE_PATH=$(echo "$BASE_PACKAGE" | tr '.' '/')

echo "🔧 Updating project name..."

# Update pom.xml & README
find . -name "pom.xml" -type f -exec $SED_CMD "s/$OLD_NAME/$PROJECT_NAME/g" {} +
find . -name "README.md" -type f -exec $SED_CMD "s/$OLD_NAME/$PROJECT_NAME/g" {} +

echo "📝 Updating package declarations..."

# Update Kotlin package names
find . -name "*.kt" -type f -exec $SED_CMD "s/$OLD_PACKAGE/$BASE_PACKAGE/g" {} +

echo "📦 Refactoring package structure..."

# Move directories safely
TARGET_DIRS=$(find . -type d -path "*$OLD_PACKAGE_PATH*" || true)

for dir in $TARGET_DIRS; do
  NEW_DIR=$(echo "$dir" | sed "s|$OLD_PACKAGE_PATH|$NEW_PACKAGE_PATH|")
  mkdir -p "$NEW_DIR"
  cp -R "$dir/"* "$NEW_DIR/" 2>/dev/null || true
done

# Remove old package directories
find . -type d -path "*lucienvirecourt*" -exec rm -rf {} + 2>/dev/null || true

echo "🧹 Cleaning template artifacts..."

# Remove setup script itself (optional)
rm -f scripts/setup.sh

echo "✅ Setup complete!"
echo ""
echo "👉 Next steps:"
echo "   docker-compose -f bootstrap/src/main/resources/docker/docker-compose.dev.yml up"
echo "   ./mvnw clean install -DskipTests -U"
echo "   ./mvnw spring-boot:run -pl bootstrap"
echo ""
echo "🚀 Happy coding!"
