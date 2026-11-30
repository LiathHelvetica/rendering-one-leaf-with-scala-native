import scala.scalanative.unsafe.*
import scala.scalanative.unsigned.*

import raylib.functions.*
import raylib.types.*

import models.*
import bob.ross.*

import scala.annotation.tailrec

import bob.ross.BobRoss.drawCircle

import cats.effect.kernel.MonadCancel

@main def main(args: String*): Unit = {

  @tailrec
  def loop(
      input: Input,
      veinNodes: List[VeinNode],
      sources: List[Source],
      leafShape: LeafShape
  )(using Zone): Unit = {
    val associations: Map[VeinNode, List[Source]] = sources
      .map(source => {
        source -> veinNodes.minBy(veinNode => Vector2Distance(veinNode, source))
      })
      .groupMap { case (_, veinNode) =>
        veinNode
      } { case (source, _) =>
        source
      }
    val newNodes = associations.map { case (veinNode, sources) =>
      val n = sources.foldLeft(V2.zero)((acc, source) =>
        acc + (source - veinNode).normalise
      )
      veinNode + (n.normalise ** input.D)
    }
    val allNodes = veinNodes ++ newNodes
    val aliveSources = sources.filterNot(source =>
      allNodes
        .find(veinNode => V2.d(source, veinNode) < input.killDistance)
        .isDefined
    )
    leafShape.grow(allNodes, input.growthFactor, input.canvas) match {
      case None => {
        BeginDrawing()
        allNodes.foreach(node =>
         drawCircle(node, input.r, input.nodeColour, input.canvas)
        )
        EndDrawing()
      }
      case Some(newShape) => {
        val candidateSources =
          Range(0, input.nDarts).map(_ => newShape.generateSource)
        val survivalSources = candidateSources.filterNot(source =>
          (allNodes ++ aliveSources)
            .find(p => V2.d(p, source) < input.killDistance)
            .isDefined
        )
        loop(input, allNodes, aliveSources ++ survivalSources, newShape)
      }
    }
  }

  Zone {
    val Green = Color(0.toUByte, 255.toUByte, 0.toUByte, 255.toUByte)
    val D = 14.0f
    val input = Input(
      D = D,
      r = D / 2,
      nDarts = 5,
      killDistance = 25.0f,
      growthFactor = 20,
      canvas = Canvas(500, 500),
      nodeColour = !Green,
      sourceColour = !Green
    )
    InitWindow(input.canvas.width, input.canvas.height, c"Leaf")
    SetTargetFPS(60)
    val veinNodes: List[VeinNode] =
      List(V2(0.0f, 10.0f), V2(0.0f, 24.0f), V2(0.0f, 38.0f))
    val initShape = RectLeaf(Point(-50, 50), Point(50, 0))
    loop(input, veinNodes, List.empty, initShape)
    while(true) {}
  }
}
