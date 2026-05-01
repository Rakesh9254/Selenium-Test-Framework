#!/bin/bash

# Selenium Test Framework - GitHub Upload Script
# This script will push your project to GitHub

echo "╔═══════════════════════════════════════════════════════════╗"
echo "║  Selenium Test Framework - GitHub Upload Script          ║"
echo "╚═══════════════════════════════════════════════════════════╝"
echo ""

# Get GitHub username and repository name
echo "📝 Please provide your GitHub information:"
echo ""
read -p "Enter your GitHub username: " GITHUB_USERNAME
read -p "Enter repository name (default: Selenium-Test-Framework): " REPO_NAME

# Use default if empty
REPO_NAME=${REPO_NAME:-Selenium-Test-Framework}

# Construct URL
GITHUB_URL="https://github.com/${GITHUB_USERNAME}/${REPO_NAME}.git"

echo ""
echo "✅ Configuration:"
echo "   GitHub Username: $GITHUB_USERNAME"
echo "   Repository Name: $REPO_NAME"
echo "   Repository URL:  $GITHUB_URL"
echo ""
echo "📋 Next steps:"
echo "   1. Go to https://github.com/new"
echo "   2. Create a repository named: $REPO_NAME"
echo "   3. Do NOT initialize with README (leave all unchecked)"
echo "   4. Click 'Create repository'"
echo "   5. Come back here and press Enter to continue"
echo ""
read -p "Press Enter when you've created the repository on GitHub..."

echo ""
echo "🔄 Adding remote and pushing code..."
echo ""

# Navigate to project directory
cd /Users/rakesh/Desktop/Selenium-Test-Framework-main

# Add GitHub remote
echo "→ Adding GitHub remote..."
git remote add origin "$GITHUB_URL"

# Verify remote
echo "→ Verifying remote..."
git remote -v

# Push to GitHub
echo ""
echo "→ Pushing code to GitHub..."
echo "   (You may be prompted to enter your GitHub credentials)"
echo "   (If asked for password, use your Personal Access Token)"
echo ""

git branch -M main
git push -u origin main

if [ $? -eq 0 ]; then
    echo ""
    echo "╔═══════════════════════════════════════════════════════════╗"
    echo "║  ✅ SUCCESS! Project uploaded to GitHub!               ║"
    echo "╚═══════════════════════════════════════════════════════════╝"
    echo ""
    echo "🎉 Your repository is now live at:"
    echo "   https://github.com/${GITHUB_USERNAME}/${REPO_NAME}"
    echo ""
    echo "📚 Next steps:"
    echo "   1. Visit your repository URL"
    echo "   2. Check that all files are there"
    echo "   3. Verify README.md displays correctly"
    echo "   4. Share the link with your team!"
    echo ""
else
    echo ""
    echo "❌ Upload failed. Please check:"
    echo "   1. Repository was created on GitHub"
    echo "   2. GitHub username is correct"
    echo "   3. You have internet connection"
    echo "   4. Personal Access Token is valid"
    echo ""
    echo "💡 Troubleshooting:"
    echo "   • Use Personal Access Token as password"
    echo "   • Generate token at: https://github.com/settings/tokens"
    echo "   • See GITHUB_UPLOAD_GUIDE.md for detailed help"
fi

echo ""
