# 🚀 QUICK COMMANDS - GitHub Upload

## Copy-Paste Ready Commands

### Step 1: Go to GitHub Website
```
Open: https://github.com/new

Fill in:
- Repository name: Selenium-Test-Framework
- Description: Enterprise-grade Selenium Test Automation Framework
- Visibility: Public (or Private if you prefer)
- Initialize: Leave ALL unchecked (important!)

Click: Create repository
```

### Step 2: Copy Your URL
After creating, GitHub shows your repository URL.
Copy the HTTPS URL (looks like):
```
https://github.com/YOUR_USERNAME/Selenium-Test-Framework.git
```

### Step 3: Execute These Commands

```bash
# Navigate to project
cd /Users/rakesh/Desktop/Selenium-Test-Framework-main

# Replace with your actual GitHub URL from Step 2
git remote add origin https://github.com/YOUR_USERNAME/Selenium-Test-Framework.git

# Ensure main branch
git branch -M main

# Push to GitHub
git push -u origin main
```

### When Prompted:
- **Username**: Your GitHub username
- **Password**: Your Personal Access Token (NOT your password!)

### Get Personal Access Token:
1. Go to: https://github.com/settings/tokens
2. Click: Generate new token
3. Select: repo (full control)
4. Click: Generate token
5. Copy the token (only shown once!)

---

## All-In-One Command

Replace `YOUR_USERNAME` with your GitHub username:

```bash
cd /Users/rakesh/Desktop/Selenium-Test-Framework-main && \
git remote add origin https://github.com/YOUR_USERNAME/Selenium-Test-Framework.git && \
git branch -M main && \
git push -u origin main
```

---

## Automated Script

```bash
cd /Users/rakesh/Desktop/Selenium-Test-Framework-main
./upload_to_github.sh
```

Script will ask you for:
- GitHub username
- Repository name
- Then guide you through rest

---

## Verify Upload

```bash
# Check remote
git remote -v

# Check commit
git log --oneline

# Check files tracked
git ls-files | wc -l
```

Expected output:
```
origin  https://github.com/YOUR_USERNAME/Selenium-Test-Framework.git (fetch)
origin  https://github.com/YOUR_USERNAME/Selenium-Test-Framework.git (push)
9396faa (HEAD -> main) Initial commit: Selenium Test Framework with comprehensive analysis and documentation
37
```

---

## After Upload

Visit: `https://github.com/YOUR_USERNAME/Selenium-Test-Framework`

You should see all 37 files!

---

## Troubleshooting

### Authentication error?
```bash
# Use this to test connection
ssh -T git@github.com

# If HTTPS fails, try SSH instead:
git remote set-url origin git@github.com:YOUR_USERNAME/Selenium-Test-Framework.git
```

### Remote already exists?
```bash
git remote remove origin
# Then add again with correct URL
```

### Wrong URL added?
```bash
git remote set-url origin https://github.com/YOUR_USERNAME/Selenium-Test-Framework.git
```

---

## That's It!

Your framework will be on GitHub in under 5 minutes! 🎉
