module io.github.piotr_janczukowicz.githubwebhook {
    requires common.webhook;
    requires transitive tools.jackson.databind;
    requires org.slf4j;
    requires org.jspecify;
    requires static java.compiler;
    requires static jdk.httpserver; // the example endpoint is the only user

    exports io.github.piotr_janczukowicz.github.webhook;

    // generated:exports begin
    exports io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration;
    exports io.github.piotr_janczukowicz.github.webhook.branchprotectionrule;
    exports io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning;
    exports io.github.piotr_janczukowicz.github.webhook.cachesync;
    exports io.github.piotr_janczukowicz.github.webhook.checkrun;
    exports io.github.piotr_janczukowicz.github.webhook.checksuite;
    exports io.github.piotr_janczukowicz.github.webhook.codescanningalert;
    exports io.github.piotr_janczukowicz.github.webhook.codescanninganalysis;
    exports io.github.piotr_janczukowicz.github.webhook.commitcomment;
    exports io.github.piotr_janczukowicz.github.webhook.common;
    exports io.github.piotr_janczukowicz.github.webhook.create;
    exports io.github.piotr_janczukowicz.github.webhook.customproperty;
    exports io.github.piotr_janczukowicz.github.webhook.custompropertyvalues;
    exports io.github.piotr_janczukowicz.github.webhook.delete;
    exports io.github.piotr_janczukowicz.github.webhook.dependabotalert;
    exports io.github.piotr_janczukowicz.github.webhook.deploykey;
    exports io.github.piotr_janczukowicz.github.webhook.deployment;
    exports io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule;
    exports io.github.piotr_janczukowicz.github.webhook.deploymentreview;
    exports io.github.piotr_janczukowicz.github.webhook.deploymentstatus;
    exports io.github.piotr_janczukowicz.github.webhook.discussion;
    exports io.github.piotr_janczukowicz.github.webhook.discussioncomment;
    exports io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning;
    exports io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot;
    exports io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance;
    exports io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning;
    exports io.github.piotr_janczukowicz.github.webhook.enterprise;
    exports io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset;
    exports io.github.piotr_janczukowicz.github.webhook.fork;
    exports io.github.piotr_janczukowicz.github.webhook.githubappauthorization;
    exports io.github.piotr_janczukowicz.github.webhook.gollum;
    exports io.github.piotr_janczukowicz.github.webhook.installation;
    exports io.github.piotr_janczukowicz.github.webhook.installationrepositories;
    exports io.github.piotr_janczukowicz.github.webhook.installationtarget;
    exports io.github.piotr_janczukowicz.github.webhook.issuecomment;
    exports io.github.piotr_janczukowicz.github.webhook.issuedependencies;
    exports io.github.piotr_janczukowicz.github.webhook.issuerelatesto;
    exports io.github.piotr_janczukowicz.github.webhook.issues;
    exports io.github.piotr_janczukowicz.github.webhook.label;
    exports io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;
    exports io.github.piotr_janczukowicz.github.webhook.member;
    exports io.github.piotr_janczukowicz.github.webhook.membership;
    exports io.github.piotr_janczukowicz.github.webhook.mergegroup;
    exports io.github.piotr_janczukowicz.github.webhook.meta;
    exports io.github.piotr_janczukowicz.github.webhook.milestone;
    exports io.github.piotr_janczukowicz.github.webhook.organization;
    exports io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty;
    exports io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues;
    exports io.github.piotr_janczukowicz.github.webhook.orgblock;
    exports io.github.piotr_janczukowicz.github.webhook.package_;
    exports io.github.piotr_janczukowicz.github.webhook.pagebuild;
    exports io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest;
    exports io.github.piotr_janczukowicz.github.webhook.ping;
    exports io.github.piotr_janczukowicz.github.webhook.project;
    exports io.github.piotr_janczukowicz.github.webhook.projectcard;
    exports io.github.piotr_janczukowicz.github.webhook.projectcolumn;
    exports io.github.piotr_janczukowicz.github.webhook.projectsv2;
    exports io.github.piotr_janczukowicz.github.webhook.projectsv2item;
    exports io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate;
    exports io.github.piotr_janczukowicz.github.webhook.public_;
    exports io.github.piotr_janczukowicz.github.webhook.pullrequest;
    exports io.github.piotr_janczukowicz.github.webhook.pullrequestreview;
    exports io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment;
    exports io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread;
    exports io.github.piotr_janczukowicz.github.webhook.push;
    exports io.github.piotr_janczukowicz.github.webhook.registrypackage;
    exports io.github.piotr_janczukowicz.github.webhook.release;
    exports io.github.piotr_janczukowicz.github.webhook.repository;
    exports io.github.piotr_janczukowicz.github.webhook.repositoryadvisory;
    exports io.github.piotr_janczukowicz.github.webhook.repositorydispatch;
    exports io.github.piotr_janczukowicz.github.webhook.repositoryimport;
    exports io.github.piotr_janczukowicz.github.webhook.repositoryruleset;
    exports io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert;
    exports io.github.piotr_janczukowicz.github.webhook.secretscanningalert;
    exports io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation;
    exports io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern;
    exports io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert;
    exports io.github.piotr_janczukowicz.github.webhook.secretscanningscan;
    exports io.github.piotr_janczukowicz.github.webhook.securityadvisory;
    exports io.github.piotr_janczukowicz.github.webhook.securityandanalysis;
    exports io.github.piotr_janczukowicz.github.webhook.sponsorship;
    exports io.github.piotr_janczukowicz.github.webhook.star;
    exports io.github.piotr_janczukowicz.github.webhook.status;
    exports io.github.piotr_janczukowicz.github.webhook.subissues;
    exports io.github.piotr_janczukowicz.github.webhook.team;
    exports io.github.piotr_janczukowicz.github.webhook.teamadd;
    exports io.github.piotr_janczukowicz.github.webhook.user;
    exports io.github.piotr_janczukowicz.github.webhook.watch;
    exports io.github.piotr_janczukowicz.github.webhook.workflowdispatch;
    exports io.github.piotr_janczukowicz.github.webhook.workflowjob;
    exports io.github.piotr_janczukowicz.github.webhook.workflowrun;

    opens io.github.piotr_janczukowicz.github.webhook.branchprotectionconfiguration to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.branchprotectionrule to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.bypassrequestsecretscanning to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.cachesync to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.checkrun to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.checksuite to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.codescanningalert to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.codescanninganalysis to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.commitcomment to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.common to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.create to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.customproperty to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.custompropertyvalues to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.delete to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.dependabotalert to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.deploykey to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.deployment to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.deploymentprotectionrule to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.deploymentreview to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.deploymentstatus to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.discussion to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.discussioncomment to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.dismissalrequestcodescanning to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.dismissalrequestdependabot to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.dismissalrequestlicensecompliance to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.dismissalrequestsecretscanning to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.enterprise to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.exemptionrequestpushruleset to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.fork to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.githubappauthorization to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.gollum to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.installation to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.installationrepositories to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.installationtarget to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.issuecomment to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.issuedependencies to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.issuerelatesto to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.issues to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.label to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.marketplacepurchase to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.member to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.membership to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.mergegroup to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.meta to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.milestone to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.organization to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.organizationcustomproperty to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.organizationcustompropertyvalues to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.orgblock to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.package_ to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.pagebuild to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.personalaccesstokenrequest to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.ping to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.project to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.projectcard to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.projectcolumn to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.projectsv2 to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.projectsv2item to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.projectsv2statusupdate to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.public_ to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.pullrequest to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.pullrequestreview to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.pullrequestreviewcomment to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.pullrequestreviewthread to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.push to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.registrypackage to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.release to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.repository to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.repositoryadvisory to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.repositorydispatch to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.repositoryimport to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.repositoryruleset to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.repositoryvulnerabilityalert to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.secretscanningalert to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.secretscanningalertlocation to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.secretscanningcustompattern to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.secretscanningpublicmonitoringalert to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.secretscanningscan to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.securityadvisory to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.securityandanalysis to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.sponsorship to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.star to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.status to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.subissues to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.team to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.teamadd to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.user to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.watch to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.workflowdispatch to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.workflowjob to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.github.webhook.workflowrun to
            tools.jackson.databind,
            common.util;
// generated:exports end
}
