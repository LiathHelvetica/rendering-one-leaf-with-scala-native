import scala.scalanative.unsafe.*
import scala.scalanative.unsigned.*

import raylib.functions.*
import raylib.types.*
import scala.annotation.tailrec
import raylib.enumerations.KeyboardKey.KEY_ENTER

@main def playground(args: String*): Unit = {

  enum GameScreen {
    case Logo
    case Title
    case Gameplay
    case Ending
  }

  case class GameState(framesCounter: Int, screen: GameScreen, gamePaused: Boolean)

  val screenWidth = 800
  val screenHeight = 450

  InitWindow(screenWidth, screenHeight, c"PROJECT: BLOCKS GAME")

  var screen = GameScreen.Logo
  var framesCounter = 0
  var gamePaused = false

  SetTargetFPS(60)

  Zone {
    val White = Color(255.toUByte, 255.toUByte, 255.toUByte, 255.toUByte)
    val Black = Color(0.toUByte, 0.toUByte, 0.toUByte, 255.toUByte)
    val Red = Color(255.toUByte, 0.toUByte, 0.toUByte, 255.toUByte)
    BeginDrawing()
    ClearBackground(!White)
    DrawCircle(0, 0, 50.0f, Black) // top left
    DrawCircle(screenWidth, screenHeight, 50.0f, Red) // bottom right
    EndDrawing()
  }
  while(true) {}
}
