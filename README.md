# JDM — Java Download Manager

A multithreaded desktop download manager built in pure Java with a Swing GUI.
JDM lets you download files over HTTP concurrently, manage a download queue,
pause/resume/cancel transfers, and keep your downloads organized — all from a
lightweight, IDM-inspired interface.

## Features

- **Multithreaded downloading** — each transfer runs on its own thread, so
  multiple files download concurrently without blocking the UI.
- **Concurrent-download limit** — cap how many downloads run at the same time;
  additional downloads wait until a slot frees up.
- **Pause, resume & cancel** — control individual transfers at any time.
- **Download queue** — enqueue downloads to run sequentially, one after another.
- **Live progress & speed** — real-time progress bars and download-speed
  reporting for every file.
- **Sorting & search** — sort downloads by name, date, or size, and search
  through them from the toolbar.
- **Removed-downloads history** — review and restore downloads you've removed.
- **Export to ZIP** — bundle downloaded files into a single archive.
- **Persistent state** — the download list, queue, removed items, and settings
  are saved to disk (via Java serialization) and restored on the next launch.
- **System-tray integration** — minimize the app to the tray and bring it back
  with a click.
- **Configurable settings** — download directory, concurrent-download limit,
  and Swing look-and-feel.

## Tech Stack

- **Language:** Java 8
- **UI:** Java Swing / AWT
- **Networking:** `java.net.HttpURLConnection`
- **Concurrency:** Java threads
- **Persistence:** Java object serialization

## Project Structure

```
src/
├── Main.java            # Entry point; restores saved state and launches the GUI
├── GUI.java             # Main window: menus, toolbar, side panel, system tray
├── EventHandler.java    # Central action handler (new/pause/resume/cancel/sort/...)
├── Download.java        # A single download: threading, HTTP transfer, progress
├── DownloadPanel.java   # Per-download UI row
├── DownloadQueue.java   # Sequential download queue + its window
├── DownloadList.java    # Serializable snapshot of all downloads
├── DownloadsInfo.java   # Serializable metadata for a single download
├── RemovedDownloads.java# Removed-downloads view and history
├── RmvQueue.java        # Serializable snapshot of removed downloads
├── DlQueue.java         # Serializable snapshot of the queue
├── SettingsInfo.java    # Serializable user settings
└── *.png                # Toolbar and UI icons
```

## Getting Started

### Prerequisites

- JDK 8 or newer

### Build & Run

The UI loads its icons from the `src/` directory using relative paths, so run
the application from the **project root**.

```bash
# Compile
javac -d out/production/JDM src/*.java

# Run from the project root
java -cp out/production/JDM Main
```

Alternatively, open the project in IntelliJ IDEA and run the `Main` class.

## Usage

1. Click **New Download** (or `Alt+N`) and paste a direct file URL.
2. Choose to download immediately or add it to the queue.
3. Use the toolbar / `Download` menu to pause, resume, cancel, or remove items.
4. Open **Settings** (`Alt+S`) to set the download folder and the maximum number
   of simultaneous downloads.

## Author

**Alireza Abedini**
