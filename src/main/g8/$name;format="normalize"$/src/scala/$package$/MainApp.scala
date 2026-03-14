package $package$

import cats.effect._

object MainApp extends IOApp {
  override def run(args: List[String]): IO[ExitCode] = {
    for {
      _ <- IO.println("Hello from $name;format="normalize"$!")
      _ <- IO.println(s"Arguments: \${args.mkString(" ")}")
    } yield ExitCode.Success
  }
}
