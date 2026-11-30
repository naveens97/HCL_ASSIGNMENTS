# Git & Version Control Practical Exercises

Hey there! 👋 Welcome to the Git practical exercises repository.

This section covers 20 hands-on, scenario-driven Git exercises designed to reflect real-world software engineering workflows—from initializing repositories and staging selective changes to managing remotes, handling merge conflicts, branch rebasing, and preparing release-ready production branches.

---

## 📂 Topic Breakdown & Workflow Scenarios

The exercises are organized chronologically (`question_1.txt` through `question_20.txt`), mapping to progressive stages in developer collaboration:

| File | Scenario / Exercise Title | Core Git Concepts & Commands Covered |
| :--- | :--- | :--- |
| **[`question_1.txt`](./question_1.txt)** | **Starting Version Control for a Billing Project** | Repository initialization (`git init -b main`) and working tree inspection (`git status`). |
| **[`question_2.txt`](./question_2.txt)** | **Configuring Identity and Making the First Commit** | Setting global user identity (`git config`) and atomic staging (`git add`, `git commit`). |
| **[`question_3.txt`](./question_3.txt)** | **Committing Only the Finished Work** | Selective file staging (`git add <file>`) to avoid committing work-in-progress files. |
| **[`question_4.txt`](./question_4.txt)** | **Joining a Team by Cloning the Repository** | Onboarding onto an existing project codebase via `git clone`. |
| **[`question_5.txt`](./question_5.txt)** | **Publishing a Local Project to GitHub** | Remote tracking setup (`git remote add origin`) and initial push (`git push -u origin main`). |
| **[`question_6.txt`](./question_6.txt)** | **Push Rejected: Syncing with Teammates** | Reconciling divergent remote branches (`git pull --rebase` or `git pull`) prior to pushing. |
| **[`question_7.txt`](./question_7.txt)** | **Keeping Passwords and Build Files Out of Git** | Setting up `.gitignore` patterns to exclude sensitive environment files and build artifacts. |
| **[`question_8.txt`](./question_8.txt)** | **A Password Was Already Committed** | Untracking cached files from version control (`git rm --cached`) without deleting local copies. |
| **[`question_9.txt`](./question_9.txt)** | **Moving from HTTPS to SSH** | Inspecting and updating remote URL configurations (`git remote set-url origin`). |
| **[`question_10.txt`](./question_10.txt)** | **Fixing the Last Commit Before Pushing** | Rewriting the immediate prior commit message or staging missing files with `git commit --amend`. |
| **[`question_11.txt`](./question_11.txt)** | **Building a Feature Without Touching main** | Isolated feature branch creation and checkout (`git checkout -b` / `git switch -c`). |
| **[`question_12.txt`](./question_12.txt)** | **Renaming and Cleaning Up Branches** | Branch housekeeping: renaming active branches (`git branch -m`) and deleting merged branches (`git branch -d`). |
| **[`question_13.txt`](./question_13.txt)** | **Merging a Finished Feature in a Straight Line** | Performing fast-forward merges to keep linear history clean. |
| **[`question_14.txt`](./question_14.txt)** | **Merging Parallel Work with a Merge Commit** | Integrating parallel branch histories using explicit 3-way merge commits (`git merge --no-ff`). |
| **[`question_15.txt`](./question_15.txt)** | **Resolving a Merge Conflict in the Website Title** | Identifying conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`), resolving edits, and completing merge commits. |
| **[`question_16.txt`](./question_16.txt)** | **Cancelling a Risky Merge** | Safely aborting an in-progress merge conflict state via `git merge --abort`. |
| **[`question_17.txt`](./question_17.txt)** | **Rebasing a Feature onto the Latest main** | Replaying feature branch commits on top of the latest upstream base (`git rebase main`). |
| **[`question_18.txt`](./question_18.txt)** | **Conflict in the Middle of a Rebase** | Resolving mid-rebase conflicts step-by-step using `git add` and `git rebase --continue`. |
| **[`question_19.txt`](./question_19.txt)** | **Merge or Rebase on a Shared Branch?** | Best practices on when to merge vs. rebase to avoid rewriting public shared history. |
| **[`question_20.txt`](./question_20.txt)** | **Release Week: Feature Branch to Production** | End-to-end release cycle: feature staging, PR preparation, release tagging, and hotfix handling. |

---

## 🛠️ How to Practice These Commands

To simulate and test these scenarios locally on your machine:

### 1. Set Up a Sandbox Directory
```bash
# Create a temporary scratch folder to practice
mkdir git-practice
cd git-practice
```

### 2. Follow Along with Any Scenario
Open the corresponding `question_X.txt` file and step through the listed commands sequentially. For example, for **Question 1**:
```bash
git init -b main
git status
```

### 3. Verifying Your Git History & Tree
Inspect branches and commit graphs at any step:
```bash
git log --oneline --graph --all
```

---

## 💡 Practical Takeaways & Best Practices

- **Commit Cleanly & Often**: Keep commits focused on a single logical change rather than bundling unrelated edits.
- **Protect Secrets Upfront**: Always configure `.gitignore` before making the initial commit; untracking committed credentials later leaves traces in git history.
- **Communicate Before Rewriting**: Use `git rebase` freely on local feature branches to keep history tidy, but prefer standard `git merge` on public/shared branches to preserve historical integrity.
- **Don't Panic on Conflicts**: Conflicts are just Git asking you which version of the truth to keep—read the markers, test your code, and commit the resolution.

---
*Feel free to reference these notes whenever you need a quick command refresher during your day-to-day workflow!*
