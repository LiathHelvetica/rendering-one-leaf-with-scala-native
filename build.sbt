scalaVersion := "3.3.7" // A Long Term Support version.

enablePlugins(ScalaNativePlugin, BindgenPlugin, VcpkgNativePlugin)

import scala.scalanative.build._
import bindgen.interface.Binding

// set to Debug for compilation details (Info is default)
logLevel := Level.Info

libraryDependencies ++= Seq("org.typelevel" %% "cats-effect" % "3.7.1", "org.typelevel" %% "cats-core" % "2.13.0")

// defaults set with common options shown
nativeConfig ~= { c =>
  c.withLTO(LTO.none) // thin
    .withMode(Mode.debug) // releaseFast
    .withGC(GC.immix) // commix
    .withLinkingOptions(_ ++ List("-lX11"))

}

Compile / nativeLinkReleaseFast / nativeConfig ~= {
  _.withLTO(LTO.thin).withMode(Mode.releaseFast)
}

Compile / nativeLinkReleaseFull / nativeConfig ~= {
  _.withLTO(LTO.full).withMode(Mode.releaseFull)
}

vcpkgDependencies := VcpkgDependencies(
  "raylib"
)

bindgenBindings += {
  Binding(
    (Compile / baseDirectory).value / "src" / "main" / "resources" / "amalgam.h",
    "raylib"
  )
    .withCImports(List("raylib.h", "raymath.h"))
    .withClangFlags(List("-I" + vcpkgConfigurator.value.includes("raylib")))
}
