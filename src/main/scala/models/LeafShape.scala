package models

import scala.scalanative.unsafe.*
import scala.scalanative.unsigned.*

import raylib.functions.*
import raylib.types.*

import scala.util.Random

trait LeafShape {
  def grow(veinNodes: List[VeinNode], f: Int, canvas: Canvas): Option[LeafShape] 

  def generateSource(using Zone): Source
}

case class Point(x: Int, y: Int)

case class RectLeaf(topLeft: Point, bottomRight: Point) extends LeafShape {

  val r = new Random()

  override def grow(sources: List[VeinNode], f: Int, canvas: Canvas): Option[LeafShape] = {
    val leftX = sources.map(_.underlying.x.toInt).min - f
    val rightX = sources.map(_.underlying.x.toInt).max + f
    val bottomY = Math.min(0, sources.map(_.underlying.y.toInt).min - f)
    val topY = sources.map(_.underlying.y.toInt).max + f
    if (leftX < -canvas.width / 2 || rightX > canvas.width / 2 || topY > canvas.height) {
      None
    } else {
      Some(RectLeaf(Point(leftX, topY), Point(rightX, bottomY)))
    }
  }

  override def generateSource(using Zone): Source = {
    val x = r.between(topLeft.x, bottomRight.x + 1)
    val y = r.between(bottomRight.y, topLeft.y + 1)
    !Vector2(x.toFloat, y.toFloat)
  }


}
