sastPocDemo() {
        // demo SAST 2025
        val process = Runtime.getRuntime().exec("whoami")
        val file = File("/")
        logger.info { "$process $file" }
    }
