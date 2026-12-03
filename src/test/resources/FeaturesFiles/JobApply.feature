

@OnlineJobApply
Feature: Apply for a job through the Create Job Advert page

  @OnlineJob
  Scenario: Recruiter creates a job with an online application
    Given the recruiter logs in to UK Teach School using "SchoolRecruiter" credentials
    When the recruiter views the dashboard
    And the recruiter completes the Job Advert Details page using "SchoolRecruiter" data
    And the recruiter completes the Application Method page for an online application using "SchoolRecruiter" data
    And the recruiter selects the options on the Publishing page
    Then the job is created and its title appears on the Broadcast page

  @ExternalJob
  Scenario: Recruiter creates a job with an external application
    Given the recruiter logs in to UK Teach School using "SchoolRecruiter" credentials
    When the recruiter views the dashboard
    And the recruiter completes the Job Advert Details page using "SchoolRecruiter" data
    And the recruiter completes the Application Method page for an external application using "SchoolRecruiter" data
    And the recruiter selects the options on the Publishing page
    Then the job is created and its title appears on the Broadcast page

  @EmailJob
  Scenario: Recruiter creates a job with an email application
    Given the recruiter logs in to UK Teach School using "SchoolRecruiter" credentials
    When the recruiter views the dashboard
    And the recruiter completes the Job Advert Details page using "SchoolRecruiter" data
    And the recruiter completes the Application Method page for an email application using "SchoolRecruiter" data
    And the recruiter selects the options on the Publishing page
    Then the job is created and its title appears on the Broadcast page