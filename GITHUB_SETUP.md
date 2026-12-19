# GitHub and CI/CD Setup

1. Sign in to GitHub in the browser.
2. Open https://github.com/new and create a public repository named `employee-management-system`.
3. Do not add a README, `.gitignore`, or license.
4. In PowerShell, run:

```powershell
cd C:\Users\ahmed\Desktop\lab11
git remote add origin https://github.com/ahmednawazqwe/employee-management-system.git
git push -u origin main
```

5. Open the repository's **Actions** tab and confirm the first run passes.
6. Push the intentional-failure commit:

```powershell
git checkout 983e494
git push --force-with-lease origin main
```

7. Capture a screenshot of the failed Actions run.
8. Return to and push the fix:

```powershell
git checkout main
git push origin main
```

9. Capture screenshots of the successful recovery run and add the repository link to the submission.
