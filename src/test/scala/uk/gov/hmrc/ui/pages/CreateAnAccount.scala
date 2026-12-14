/*
 * Copyright 2025 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.By
import org.openqa.selenium.support.ui.ExpectedConditions
import uk.gov.hmrc.configuration.TestEnvironment

import java.nio.file.Paths

object CreateAnAccount extends BasePage {

  val continueButton: By       = By.className("govuk-button")
  val confirmAnswersButton: By = By.cssSelector("button.govuk-button")

  private val url: String = TestEnvironment.url("platform-test-example-frontend")

  def goTo(): Unit = {
    get(url)
    fluentWait.until(ExpectedConditions.urlContains(url))
  }

  def chooseCreateAnAccount(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    val createAnAccountButton: By = By.id("value_0")
    selectCheckbox(createAnAccountButton)
    click(continueButton)
  }

  def addAName(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    val accountNameInput: By = By.id("value")
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(accountNameInput))
    sendKeys(accountNameInput, "Persons Name")
    click(continueButton)
  }

  def addAnEmail(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    val accountEmailInput: By = By.id("value")
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(accountEmailInput))
    sendKeys(accountEmailInput, "PersonsEmail")
    click(continueButton)
  }

  def selectALocation(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    val locationNameInput: By = By.id("value")
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locationNameInput))
    sendKeys(locationNameInput, "Germany")
    click(continueButton)
  }

  def submitDOB(day: String, month: String, year: String): Unit = {
    val dayInput: By   = By.id("value.day")
    val monthInput: By = By.id("value.month")
    val yearInput: By  = By.id("value.year")

    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(dayInput))
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(monthInput))
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(yearInput))

    sendKeys(dayInput, day)
    sendKeys(monthInput, month)
    sendKeys(yearInput, year)

    click(continueButton)
  }

  def addNationality(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    fluentWait.until(ExpectedConditions.presenceOfElementLocated(By.id("value_0")))
    fluentWait.until(ExpectedConditions.presenceOfElementLocated(By.id("value_1")))
    selectCheckbox(By.id("value_0"))
    selectCheckbox(By.id("value_1"))
    click(continueButton)
  }

  def uploadID(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    val resource = Option(getClass.getResource("/images/TestImage.png"))
      .getOrElse(
        throw new IllegalStateException(
          "Missing test resource: /images/TestImage.png"
        )
      )

    val imagePath = Paths.get(resource.toURI).toAbsolutePath.toString

    val chooseFile = fluentWait.until(
      ExpectedConditions.presenceOfElementLocated(
        By.cssSelector("input[type='file']")
      )
    )

    chooseFile.sendKeys(imagePath)

    fluentWait.until(
      ExpectedConditions.textToBe(
        By.cssSelector(".govuk-file-upload-button__status"),
        Paths.get(imagePath).getFileName.toString
      )
    )

    fluentWait
      .until(
        ExpectedConditions.elementToBeClickable(
          By.cssSelector("button.govuk-button[type='submit']")
        )
      )
      .click()
  }

  def chooseLikeAPet(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    val likeAPetOption: By = By.id("value_0")
    fluentWait.until(ExpectedConditions.presenceOfElementLocated(likeAPetOption))
    click(likeAPetOption)
    click(continueButton)
  }

  def confirmAnswers(verifyUrl: String): Unit = {
    fluentWait.until(ExpectedConditions.urlContains(verifyUrl))
    fluentWait.until(ExpectedConditions.presenceOfElementLocated(confirmAnswersButton))
    fluentWait.until(ExpectedConditions.elementToBeClickable(confirmAnswersButton))
    click(confirmAnswersButton)
  }

  def confirmation: String = {
    val heading = By.tagName("h1")
    fluentWait.until(ExpectedConditions.textToBePresentInElementLocated(heading, successful))
    successful
  }

  val successful: String = "Account created"
}
