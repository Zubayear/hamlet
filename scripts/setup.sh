#!/bin/bash

set -e

MARKER_FILE=".template_initialized"

echo "🚀 Template setup starting..."

# ---- SELF-HEAL: remove garbage from bad templates ----
echo "🧹 Cleaning template garbage..."
find . -name "*''" -type f -delete 2>/dev/null || true

# ---- PREVENT RE-RUN ----
if [ -f "$MARKER_FILE" ]; then
  echo "⚠️  Project already initialized. Skipping setup."
  echo "👉 Delete $MARKER_FILE if you want to re-run."
  exit 0
fi

# ---- INPUT ----
read -p "📦 Project name (e.g. my-service): " PROJECT_NAME
read -p "📛 Base package (e.g. com.example.myservice): " BASE_PACKAGE

# ---- VALIDATION ----
if [[ -z "$PROJECT_NAME" || -z "$BASE_PACKAGE" ]]; then
  echo "❌ Project name and base package are required"
  exit 1
fi

# ---- TEMPLATE DEFAULTS ----
OLD_NAME="hamlet"
OLD_PACKAGE="com.lucienvirecourt.hamlet"

OLD_PACKAGE_PATH=$(echo "$OLD_PACKAGE" | tr '.' '/')
NEW_PACKAGE_PATH=$(echo "$BASE_PACKAGE" | tr '.' '/')

echo "🔧 Updating project name..."

# Replace project name safely (word boundary)
find . -type f \( -name "*.xml" -o -name "*.md" \) | while read -r file; do
  perl -pi -e "s/\b$OLD_NAME\b/$PROJECT_NAME/g" "$file"
done

echo "📝 Updating package declarations..."

# Replace package names in Kotlin files
find . -type f -name "*.kt" | while read -r file; do
  perl -pi -e "s/$OLD_PACKAGE/$BASE_PACKAGE/g" "$file"
done

echo "📦 Refactoring package structure..."

# Move only if old package path still exists
find . -type d -path "*$OLD_PACKAGE_PATH" | while read -r dir; do

  # Skip if already migrated
  if [[ "$dir" == *"$NEW_PACKAGE_PATH"* ]]; then
    continue
  fi

  NEW_DIR=$(echo "$dir" | sed "s|$OLD_PACKAGE_PATH|$NEW_PACKAGE_PATH|")

  if [ ! -d "$NEW_DIR" ]; then
    echo "➡️  Moving $dir → $NEW_DIR"
    mkdir -p "$(dirname "$NEW_DIR")"
    mv "$dir" "$NEW_DIR"
  fi
done

echo "🧹 Cleaning empty directories..."
find . -type d -empty -delete || true

# ---- MARK INITIALIZED ----
touch "$MARKER_FILE"

echo ""
echo "✅ Setup complete!"
echo ""
echo "👉 Next steps:"
echo "   docker-compose -f bootstrap/src/main/resources/docker/docker-compose.dev.yml up"
echo "   ./mvnw clean install -DskipTests -U"
echo "   ./mvnw spring-boot:run -pl bootstrap"
echo ""
echo "💡 Tip: Run again safely anytime"
echo "🚀 Happy coding!"
