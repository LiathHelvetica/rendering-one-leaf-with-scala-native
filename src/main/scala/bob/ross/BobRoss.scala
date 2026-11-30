package bob.ross

import scala.scalanative.unsafe.*
import scala.scalanative.unsigned.*

import raylib.functions.*
import raylib.types.*

import models.*
import cats.effect.kernel.Resource
import cats.*

// TODO: a capability permit? capabilities? capture checking?
// is there a way to skip object
// is there a way to make it impossible to create Permit outside

object BobRoss {

  def drawCircle(where: V2, radius: Float, colour: Color, canvas: Canvas)(using
      Zone
  ): Unit = DrawCircle(where.x.toInt + canvas.width / 2, where.y.toInt + canvas.height, radius, colour)
}
