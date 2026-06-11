# Launch Modes Playground

A comprehensive, interactive learning environment for Android Activity Launch Modes with realistic examples and detailed explanations.

## Overview

This playground covers all Android launch modes with hands-on examples that demonstrate the behavior of each mode in real-world scenarios.

## Launch Modes Covered

### 1. Standard (Default)
**File:** `StandardLaunchModeActivity.kt`
**Behavior:** Creates a new instance every time
**Use Case:** Email composition - multiple drafts can be composed simultaneously

### 2. SingleTop
**File:** `SingleTopLaunchModeActivity.kt`
**Behavior:** Reuses instance if at top of stack, otherwise creates new
**Use Case:** Search screens, notification actions where you don't want duplicates at top

### 3. SingleTask
**File:** `SingleTaskLaunchModeActivity.kt`
**Behavior:** Only one instance in system, clears all activities above when called
**Use Case:** App home screen, browser main activity

### 4. SingleInstance
**File:** `SingleInstanceLaunchModeActivity.kt`
**Behavior:** Only instance in system, lives in isolated task alone
**Use Case:** Phone dialer, video call screens that must be completely isolated

### 5. SingleInstancePerTask (API 12+)
**File:** `SingleInstancePerTaskActivity.kt`
**Behavior:** One instance per task (not per system)
**Use Case:** Document editors where each document is in its own task

## Additional Concepts

### Task Affinity
**Files:** `TaskAffinityDemoActivity.kt`, `TaskAffinityActivity1/2/3.kt`
- Demonstrates how activities with different affinities group into different tasks
- Shows default vs custom affinity behavior
- Real-world examples: Separating browse vs checkout flows

### Intent Flags
**File:** `FlagsDemoActivity.kt`
Covers all major intent flags:
- `FLAG_ACTIVITY_NEW_TASK`
- `FLAG_ACTIVITY_CLEAR_TOP`
- `FLAG_ACTIVITY_CLEAR_TASK`
- `FLAG_ACTIVITY_SINGLE_TOP`
- `FLAG_ACTIVITY_NO_HISTORY`
- `FLAG_ACTIVITY_REORDER_TO_FRONT`

Shows common combinations like logout patterns and notification navigation.

## How to Use

1. Launch the app and click "Start Launch Modes Playground"
2. Select any launch mode or concept to explore
3. Each example includes:
   - Clear explanation of the behavior
   - Real-world use cases
   - Interactive buttons to test the behavior
   - Visual feedback showing task IDs and instance counts
   - Helpful dialogs explaining what will happen

## Testing Tips

1. **Use Recent Apps:** Switch between tasks to see different task behaviors
2. **Press Back Button:** Observe which activities remain in the stack
3. **Check Task IDs:** Compare task IDs to understand task relationships
4. **Count Instances:** Watch how instance counts change with different modes
5. **Follow Test Scenarios:** Each activity includes specific test cases to try

## Key Differences Quick Reference

| Launch Mode | Instances | Tasks | Activities Above | onNewIntent |
|------------|-----------|-------|------------------|-------------|
| Standard | Multiple | Any | Allowed | No |
| SingleTop | Multiple | Any | Allowed | Yes (if at top) |
| SingleTask | One | Own task | Cleared | Yes |
| SingleInstance | One | Isolated task | None allowed | Yes |
| SingleInstancePerTask | One per task | Multiple | Allowed | Yes |

## Real-World Scenarios

### Scenario 1: Email App
- **Inbox:** SingleTask (main entry point)
- **Compose:** Standard (multiple drafts)
- **Settings:** SingleTop (no duplicate on top)

### Scenario 2: Shopping App
- **Browse:** Standard affinity
- **Checkout:** Custom affinity (separate task)
- **Payment:** SingleInstancePerTask (one per checkout session)

### Scenario 3: Social Media
- **Feed:** SingleTask (main screen)
- **Post Detail:** Standard
- **Share Dialog:** FLAG_ACTIVITY_NO_HISTORY

## Files Structure

```
launchmode/
├── LaunchModeMainActivity.kt          # Main entry point
├── StandardLaunchModeActivity.kt      # Standard mode demo
├── SingleTopLaunchModeActivity.kt     # SingleTop mode demo
├── SingleTaskLaunchModeActivity.kt    # SingleTask mode demo
├── SingleInstanceLaunchModeActivity.kt # SingleInstance mode demo
├── SingleInstancePerTaskActivity.kt   # SingleInstancePerTask demo
├── TaskAffinityDemoActivity.kt        # Task affinity main demo
├── TaskAffinityActivity1.kt           # Default affinity example
├── TaskAffinityActivity2.kt           # Custom affinity 1
├── TaskAffinityActivity3.kt           # Custom affinity 2
├── FlagsDemoActivity.kt               # Intent flags demo
└── NoHistoryTestActivity.kt           # NO_HISTORY flag test
```

## Manifest Configuration

All activities are properly configured in `AndroidManifest.xml` with:
- Appropriate launch modes
- Custom task affinities where needed
- Export settings

## Learning Path

**Recommended order:**
1. Start with **Standard** - understand the baseline
2. Move to **SingleTop** - see how reuse works at the top
3. Explore **SingleTask** - understand clearing above
4. Try **SingleInstance** - see complete isolation
5. Test **SingleInstancePerTask** - understand task-scoped behavior
6. Experiment with **Task Affinity** - group activities
7. Master **Intent Flags** - runtime control

## Notes

- All examples include visual feedback (different background colors)
- Task IDs are displayed to help understand task relationships
- Instance counters help track object creation
- Dialog explanations guide you through test scenarios
- Each activity can be finished independently

## Security Considerations

- All activities are marked as `exported="false"` for security
- No sensitive data is displayed in the examples
- Proper intent validation is demonstrated

Enjoy learning about Android Launch Modes! 🚀

