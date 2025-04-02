Feature: Manage Training Sessions with Ox-CAFE
  As a user of Ox-CAFE
  I want to create and manage training sessions
  So that I can provide a seamless experience for trainers and trainees

  Scenario: Create a new training session from a template
    Given I am logged in as a "formateur"
    And I have access to the Ox-CAFE interface
    When I select a training template
    And I configure the session details
    And I create the session
    Then a new training session should be created
    And the session should be inactive
    And the session should be visible in the list of sessions
    And the session details should match the configured details

  Scenario: Remove an inactive training session
    Given I am logged in as a "formateur"
    And there is an inactive training session
    When I remove the session
    Then the session should no longer be visible in the list of sessions

  Scenario: Deploy a training session
    Given I am logged in as a "formateur"
    And I have access to the Ox-CAFE interface
    And I have created a training session
    When I deploy the session
    Then the session details should indicate that the session is active
    And the associated VMs should be created

  Scenario: Decommission a deployed training session
    Given I am logged in as a "formateur"
    And I have access to the Ox-CAFE interface
    And there is a deployed training session
    When I decommission the session
    Then the session details should indicate that the session is inactive
    And the associated VMs should be deleted

  Scenario: Add a new trainee to an inactive session
    Given I am logged in as a "formateur"
    And there is an inactive training session
    When I add a new trainee to the session
    Then the trainee should be added to the session
    And the session details should reflect the updated list of trainees

  Scenario: Remove a trainee from an inactive session
    Given I am logged in as a "formateur"
    And there is an inactive training session with trainees
    When I remove a trainee from the session
    Then the trainee should be removed from the session
    And the session details should reflect the updated list of trainees

  Scenario: Edit a training session
    Given I am logged in as a "formateur"
    And there is an inactive training session
    When I edit the session details
    Then the session details should be updated
    And the updated details should be visible in the list of sessions

  Scenario: Remove a trainee from an active session
    Given I am logged in as a "formateur"
    And there is an active training session with trainees
    When I remove a trainee from the session
    Then the trainee should be removed from the session
    And the session details should reflect the updated list of trainees
    And the associated VMs should be removed accordingly

  Scenario: Add a new trainee to an active session
    Given I am logged in as a "formateur"
    And there is an active training session
    When I add a new trainee to the session
    Then the trainee should be added to the session
    And the session details should reflect the updated list of trainees
    And the associated VMs should be created for the new trainee