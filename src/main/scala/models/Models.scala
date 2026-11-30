package models

import raylib.functions.*
import raylib.types.*

case class Canvas(
    width: Int,
    height: Int
)

case class Input(
    D: Float,
    r: Float,
    nDarts: Int,
    killDistance: Float,
    growthFactor: Int,
    canvas: Canvas,
    nodeColour: Color,
    sourceColour: Color
)

type VeinNode = V2
type Source = V2
