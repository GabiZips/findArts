# ArtFinder user guide

[Português (Brasil)](guia.md) · [Back to the project](../README.en.md)

## Download and install

Open [Releases](https://github.com/GabiZips/findArts/releases/latest) and expand **Assets**. Choose the file for your device.

| Device | File | How to open it |
| --- | --- | --- |
| Windows x64 | `ArtFinder-Windows-Setup.exe` | Close ArtFinder and run the installer. Install over your existing copy to update it. |
| Windows x64 portable | `ArtFinder-Windows.exe` | Open the executable. |
| Android 10 or newer | `ArtFinder-Android-10-16.apk` | Open the downloaded APK and confirm installation. Android may ask you to allow installs from the browser or file manager you used. |

Official binaries are under **Assets**. For a GitHub Actions build, extract the ZIP before opening the executable or APK.

## Run your first search

**Windows in Rust.** Open **Search**, choose a source such as **Safebooru**, enter a tag of your choice, and click **Search**. To combine queries, separate them with semicolons. Set a page count or select **Until the end**. The results grid offers **Compact**, **Large**, and **One per row**.

**Android.** Enter a query under **Search without saving** and choose sources. To reuse terms, create a category in **Tags → New**. Clear the search field to return to saved categories.

Both apps support a page count or **Until the end**. Results appear page by page and remain visible after cancellation. On Windows, **Saved** includes downloaded favorites. In Settings, **Restore last download links** recovers the most recently cleared index from 0.12.0 if the files still exist. **Check for missing files** removes broken links.

To use the same category across several sources, add source-specific queries such as another spelling or a translation. In Windows Rust, use **Settings → Categories and library** and select the category tags for that source. On Android, edit the category in **Tags** and open **Source-specific tags**.

## Save, download, and organize

- **Save** keeps the post in the ArtFinder library.
- **Download** saves the file. Android downloads also appear under `Pictures/ArtFinder`. In Windows Rust, open the downloads folder from **Settings**.
- Use **Collections** to group artwork. In Windows Rust, use the card's **⋯** menu to assign a collection.
- If a thumbnail is protected, use **Show image** to reveal that artwork before opening it.

## Set up sources

On Windows, open **Settings → Credentials**, choose the field, and click **Save to system vault**. On Android, use **Settings → Sources and credentials**.

| Source | Required or optional fields |
| --- | --- |
| Safebooru and e621 | Public search requires no key. |
| Danbooru | `DANBOORU_LOGIN` and `DANBOORU_API_KEY` for authenticated requests. Public search is also available. |
| Gelbooru | `GELBOORU_USER_ID` and `GELBOORU_API_KEY`. |
| Pixiv | `PIXIV_REFRESH_TOKEN` from your own account. |
| Tumblr | `TUMBLR_API_KEY` for tag search. |
| Bluesky | `BSKY_HANDLE` and an app password in `BSKY_PASSWORD`. Both apps support public searches without an account when the service allows them. |
| DeviantArt | `DEVIANTART_CLIENT_ID` and `DEVIANTART_CLIENT_SECRET`. |

Enter credentials on the device where you use ArtFinder. Keep tokens, keys, and app passwords out of Issues and screenshots.

## Move from legacy Windows to Rust

1. Open the Rust version and go to **Settings → Import categories from installed ArtFinder**.
2. Choose **Import Windows categories** to copy tags and source-specific settings.
3. Use the Windows library import button to copy favorites and downloads separately.
4. Save credentials to the new version's vault. To use values from a previous `.env` temporarily, choose **Use credentials from the installed ArtFinder .env for this session**.

Windows Rust uses `%LOCALAPPDATA%\ArtFinder-Rust`. Legacy Windows uses `%LOCALAPPDATA%\ArtFinder`.

## Pair PC and Android

1. Connect both devices to the same private network.
2. On Windows, open **Settings → Pair with another device**. Select **Include credentials in transfer** if you want to include them with your categories. Generate and copy the code.
3. On Android, open **Settings → Pair with PC**, paste the code, choose **Merge tags** or **Replace tags**, and tap **Import configuration**. Choose **Merge** to keep categories already on your phone.

The code expires after five minutes, works once, and transfers categories and any selected credentials. Treat it like a temporary password.

## Troubleshooting

| Symptom | What to check |
| --- | --- |
| Empty search results | Try a tag on **Safebooru**, then check sources, source-specific queries, and filters. In Windows Rust, open **Activity** for source errors. |
| A source returns HTTP 401 or 403 | Check the credential required by that source and confirm it still has access. |
| Android refuses to update | Use the signed APK from Releases and check that the installed app has the same signing certificate. Preserve app data while you investigate. |
| Pairing code expires or cannot connect | Generate a new code and check that PC and phone can reach each other. Guest Wi-Fi networks may isolate devices. |

When reporting an issue, include the app version, operating system, and reproduction steps. Remove personal data from attachments. [Open an Issue](https://github.com/GabiZips/findArts/issues/new/choose) · [Security](../SECURITY.md)
