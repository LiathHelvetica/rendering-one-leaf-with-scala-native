package models

import scala.scalanative.unsafe.*
import scala.scalanative.unsigned.*

import raylib.functions.*
import raylib.types.*

class V2(val underlying: Vector2) {

  def tupled: (Float, Float) = {
    underlying.x -> underlying.y
  }

  def x: Float = underlying.x

  def y: Float = underlying.y

  override def equals(that: Any): Boolean = tupled.equals(that)

  override def hashCode(): Int = tupled.hashCode()

  override def toString(): String = tupled.toString()

  def +(other: V2)(using Zone): V2 = Vector2Add(underlying, other)

  def -(other: V2)(using Zone): V2 = Vector2Subtract(underlying, other)

  def **(s: Float)(using Zone): V2 = Vector2Scale(underlying, s)

  def normalise(using Zone): V2 = Vector2Normalize(underlying)
}

object V2 {
  given Conversion[V2, Vector2] = _.underlying
  given Conversion[Vector2, V2] = V2.apply

  def apply(vector2: Vector2): V2 = new V2(vector2)

  def apply(x: Float, y: Float)(using Zone): V2 = !Vector2(x, y)

  def zero(using Zone): V2 = V2(Vector2Zero())

  def d(v1: V2, v2: V2)(using Zone): Float = Vector2Distance(v1, v2)
}
