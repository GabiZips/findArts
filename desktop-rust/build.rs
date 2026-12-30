use std::env;
use std::path::PathBuf;
use std::process::Command;

fn main() {
    println!("cargo:rerun-if-changed=../assets/artfinder.ico");
    println!("cargo:rerun-if-changed=artfinder.rc");
    if env::var("CARGO_CFG_TARGET_OS").as_deref() != Ok("windows") {
        return;
    }

    let out = PathBuf::from(env::var_os("OUT_DIR").unwrap()).join("artfinder.res");
    // A regular PowerShell session may not have the Windows SDK on PATH.
    let rc = env::var_os("ProgramFiles(x86)")
        .map(PathBuf::from)
        .and_then(|root| root.join("Windows Kits/10/bin").read_dir().ok())
        .into_iter()
        .flatten()
        .flatten()
        .map(|entry| entry.path().join("x64/rc.exe"))
        .filter(|path| path.is_file())
        .max()
        .unwrap_or_else(|| PathBuf::from("rc.exe"));
    let status = Command::new(rc)
        .args(["/nologo", "/fo"])
        .arg(&out)
        .arg("artfinder.rc")
        .status()
        .expect("Install the Windows SDK to compile the ArtFinder icon");
    assert!(status.success(), "Could not compile the ArtFinder icon");
    println!("cargo:rustc-link-arg-bins={}", out.display());
}
