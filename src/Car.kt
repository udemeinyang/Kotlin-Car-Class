class Car(carBrand: String) {
    private var isTurnOn = false
    var speed = 0
    var brand =  carBrand

    fun startEngine() {
        println("brarm, brarm, `brarmbrarmbrarmammmmmm")
        Thread.sleep(1000)
        println("You $brand is now turn onn")
        Thread.sleep(1000)

        isTurnOn = true

    }

    fun drive(speed: Int ) {
        if (isTurnOn) {
            if (speed > 0) {
                println("Car is Driving")
            } else {
                println("Car is Parked")
            }

        } else {
            println("Car cannot drive with engine turned off")
        }


    }

    fun turnOffEngine() {
      if (isTurnOn) {
          isTurnOn = false
          println("Engine  turn off successfully ")
      } else {
          println("Your Engine is al ready turned off ")
      }

    }

}