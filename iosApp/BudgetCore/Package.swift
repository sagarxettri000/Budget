// swift-tools-version: 6.0

import PackageDescription

let package = Package(
    name: "BudgetCore",
    platforms: [
        .iOS(.v16),
        .macOS(.v13),
    ],
    products: [
        .library(name: "BudgetCore", targets: ["BudgetCore"]),
    ],
    dependencies: [
        .package(url: "https://github.com/sqlcipher/SQLCipher.swift.git", exact: "4.20.0"),
    ],
    targets: [
        .target(
            name: "BudgetCore",
            dependencies: [
                .product(name: "SQLCipher", package: "SQLCipher.swift"),
            ],
            cSettings: [
                .define("SQLITE_HAS_CODEC", to: nil),
            ],
            swiftSettings: [
                .define("SQLITE_HAS_CODEC"),
            ],
            linkerSettings: [
                .linkedFramework("Security"),
            ]
        ),
        .testTarget(
            name: "BudgetCoreTests",
            dependencies: ["BudgetCore"]
        ),
    ],
    swiftLanguageModes: [.v5]
)
