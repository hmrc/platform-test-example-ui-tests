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

package uk.gov.hmrc.ui.specs

import uk.gov.hmrc.ui.pages.CreateAnAccount

class CreateAnAccountSpec extends BaseSpec {

  Feature("Create an account") {

    // This test is Not tagged with 'ExampleTaggedTest' ScalaTest tag.
    // This test will not run if the 'ExampleTaggedTest' tag is used in test execution.
    Scenario("User creates an account") {

      Given("I am on the home screen of the pet service and select to create an account")
      CreateAnAccount.goTo()
      CreateAnAccount.chooseCreateAnAccount("whatWouldYouLikeToDo")

      When("I submit a request creating an account")
      CreateAnAccount.addAName("whatIsYourName")
      CreateAnAccount.addAnEmail("whatIsYourEmail")
      CreateAnAccount.selectALocation("chooseLocation")
      CreateAnAccount.submitDOB("01", "01", "2000")
      CreateAnAccount.addNationality("whatNationality")
      CreateAnAccount.uploadID("uploadFile")
      CreateAnAccount.chooseLikeAPet("whatPetLike")
      CreateAnAccount.confirmAnswers("check-your-answers")

      Then("I receive confirmation that my request was successful")
      CreateAnAccount.confirmation should be(CreateAnAccount.successful)
    }
  }
}
