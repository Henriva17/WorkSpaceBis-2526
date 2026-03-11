# Git Push Error and Solution

## Problem

When trying to push the project to GitHub using:

```bash
git push -u origin main

This error means that GitHub refused the push because the authentication was done using the wrong GitHub account.

The repository owner is Henriva17

Git attempted to push using Henri503

Since Henri503 does not have permission to push to this repository, GitHub returned 403 Forbidden

git config --global user.name
git config --global user.email

Possible Causes
1. Cached GitHub Credentials

Git may have stored credentials for the account Henri503 and reused them automatically.

2. Wrong Personal Access Token

A token might have been created for the wrong account or Git may have reused an old one.

3. Repository Visibility

The repository was initially private.

Changing it to public only allows people to view the repository.
It does not give permission to push.

Only authorized accounts can push changes.

Troubleshooting Steps
1. Checked Stored Credentials

Attempted to inspect the stored credentials:
Get-Content $HOME\.git-credentials

2. Changed Credential Helper

Reset the Git credential helper:

git config --global --unset credential.helper
git config --global credential.helper manager-core

3. Push Eventually Succeeded

After the configuration changes, the push worked:

To https://github.com/Henriva17/WorkSpaceBis-2526.git
 * [new branch] main -> main
branch 'main' set up to track 'origin/main'.