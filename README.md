# Applicants test project

## Git workflow

1. Clone project from GitHub
2. Create own branch
3. Every task should be done in a separate commit
4. Create MR at the end

## Tasks

1. Fix JSON deserialization for DetailUseCase
   * Fix invocation of DetailUseCase in DetailUseCaseModel
2. Fix Memory Leaks in ListFragment and DetailFragment
3. Restore list state when going back to ListFragment from DetailFragment
4. Migrate listLoadingView in ListFragment to Jetpack Compose
5. Simplify ListUseCaseModel and DetailUseCaseModel
6. Properly handle WebView in onRenderProcessGone in DetailsFragment
7. Inject ListUseCase and DetailUseCase using Koin
8. Add ProGuard rules to keep models for Gson and enable minification for release build
9. Restore state in ListFragment when rotating Activity