# FirstSpringApp

Exercise 16, task 1. A Spring MVC controller serves plain text and a Thymeleaf page.

## Run

1. Open the folder containing pom.xml in IntelliJ IDEA. Choose JDK 21 and let Maven finish importing dependencies.
2. Run FirstSpringAppApplication using the green triangle next to main. Keep the app running while you visit the links below.
3. Stop the app before starting FirstRestAPI. Both use port 8080.

From a Windows PowerShell terminal in this folder, you can also run `.\mvnw.cmd spring-boot:run`. Run tests with `.\mvnw.cmd test`. On macOS or Linux use `./mvnw` in place of `.\mvnw.cmd`.

## Try it

| Open in your browser | What happens |
| --- | --- |
| [Home](http://localhost:8080/) | @ResponseBody sends the returned string directly to the browser. |
| [Default greeting](http://localhost:8080/greeting) | With no name parameter, the controller uses World. |
| [Named greeting](http://localhost:8080/greeting?name=Vistula) | The name comes from the URL. Type another name and click Say hello. |

In HelloController, the greeting method adds the name to the model and returns the view name `greeting`. Thymeleaf reads `src/main/resources/templates/greeting.html` and inserts the name into the heading. The university logo in the static images folder comes from the exercise slides.
