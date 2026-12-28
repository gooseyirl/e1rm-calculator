import XCTest

/**
 * The App Review demo video (Guideline 2.1), recorded by
 * `.github/scripts/record_ios_review_demo.sh`. Only the ReviewDemo scheme
 * runs it.
 *
 * Starts on the Home Screen and taps the app icon, so the video shows the
 * launch. Then the calculator (140 kg x 3 at RPE 8), the training
 * percentages, the Sets Planner and Settings. A fresh install every time, so
 * kg and the default settings. Keep it between 20 and 35 seconds.
 */
final class ReviewDemoUITests: XCTestCase {
    private let app = XCUIApplication()

    func testReviewDemo() throws {
        let springboard = XCUIApplication(bundleIdentifier: "com.apple.springboard")
        XCUIDevice.shared.press(.home)
        // The script starts recording when this file appears.
        if let ready = ProcessInfo.processInfo.environment["DEMO_READY_FILE"] {
            FileManager.default.createFile(atPath: ready, contents: nil)
        }
        pause(1.5)

        // Launch from the Home Screen.
        let icon = springboard.icons["Max Out"]
        for _ in 0..<5 where !icon.isHittable { springboard.swipeLeft() }
        icon.tap()

        // The calculator.
        let weight = app.textFields["Enter weight"]
        XCTAssert(weight.waitForExistence(timeout: 15))
        pause(0.5)
        weight.tap()
        weight.typeText("140")
        let reps = app.textFields["Enter reps"]
        reps.tap()
        reps.typeText(XCUIKeyboardKey.delete.rawValue + "3")
        app.buttons.matching(NSPredicate(format: "label BEGINSWITH 'RPE: '")).firstMatch.tap()
        app.buttons.matching(NSPredicate(format: "label BEGINSWITH 'RPE 8.0'")).firstMatch.tap()
        pause(0.5)
        app.buttons["Calculate 1RM"].tap()
        pause(1.2)
        app.swipeUp()
        pause(1.5)

        // The Sets Planner, filled in from the result.
        openMenu("Sets Planner")
        pause(0.8)
        app.buttons["Generate Sets"].tap()
        pause(1.0)
        app.swipeUp()
        pause(1.5)
        back()

        // Settings.
        openMenu("Settings")
        pause(2.5)
        back()
    }

    private func openMenu(_ item: String) {
        app.navigationBars.buttons.firstMatch.tap()
        let button = app.buttons[item]
        XCTAssert(button.waitForExistence(timeout: 5))
        button.tap()
    }

    private func back() {
        app.navigationBars.buttons.element(boundBy: 0).tap()
    }

    private func pause(_ s: TimeInterval) { Thread.sleep(forTimeInterval: s) }
}
