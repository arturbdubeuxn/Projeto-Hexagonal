package com.dubeux.hexagonal.architecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

@AnalyzeClasses(packages = "com.dubeux.hexagonal", importOptions = ImportOption.DoNotIncludeTests.class)
public class NamingConventionTest {

    @ArchTest
    public static final ArchRule consumer_reside_only_consumer_package = classes()
            .that()
            .haveNameMatching(".*Consumer")
            .should()
            .resideInAPackage("..Adapters.In.Consumer")
            .as("Consumer classes resides inside package adapters in packages");

    @ArchTest
    public static final ArchRule mapper_reside_only_mapper_package = classes()
            .that()
            .haveNameMatching(".*Mapper")
            .should()
            .resideInAnyPackage("..Adapters.In.Consumer.Mapper", "..Adapters.In.Controller.Mapper", "..Adapters.Out.Client.Mapper", "..Adapters.Out.Repository.Mapper")
            .as("Mapper classes should reside inside mapper package in controller, client, consumer or repository classes");

    @ArchTest
    public static final ArchRule controller_reside_only_controller_package = classes()
            .that()
            .haveNameMatching(".*Controller")
            .should()
            .resideInAPackage("..Adapters.In.Controller")
            .as("controller classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule adapter_reside_only_adapter_package = classes()
            .that()
            .haveNameMatching(".*Adapter")
            .should()
            .resideInAnyPackage("..Adapters.Out")
            .as("adapter classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule use_case_reside_only_use_case_package = classes()
            .that()
            .haveNameMatching(".*UseCase")
            .should()
            .resideInAPackage("..Application.Core.Usecase")
            .as("use_case classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule input_port_reside_only_input_port_package = classes()
            .that()
            .haveNameMatching(".*InputPort")
            .should()
            .resideInAPackage("..Application.Ports.In")
            .as("input_port classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule output_port_reside_only_output_port_package = classes()
            .that()
            .haveNameMatching(".*OutputPort")
            .should()
            .resideInAPackage("..Application.Ports.Out")
            .as("output_port classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule config_reside_only_config_package = classes()
            .that()
            .haveNameMatching(".*Config")
            .should()
            .resideInAPackage("..Config")
            .as("config classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule client_reside_only_client_package = classes()
            .that()
            .haveNameMatching(".*Client")
            .should()
            .resideInAPackage("..Adapters.Out.Client")
            .as("client classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule repository_reside_only_repository_package = classes()
            .that()
            .haveNameMatching(".*Repository")
            .should()
            .resideInAPackage("..Adapters.Out.Repository")
            .as("repository classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule entity_reside_only_entity_package = classes()
            .that()
            .haveNameMatching(".*Entity")
            .should()
            .resideInAPackage("..Adapters.Out.Repository.Entity")
            .as("entity classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule request_reside_only_request_package = classes()
            .that()
            .haveNameMatching(".*Request")
            .should()
            .resideInAPackage("..Adapters.In.Controller.Request")
            .as("request classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule response_reside_only_response_package = classes()
            .that()
            .haveNameMatching(".*Response")
            .should()
            .resideInAnyPackage("..Adapters.In.Controller.Response", "..Adapters.Out.Client.Response")
            .as("response classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule message_reside_only_message_package = classes()
            .that()
            .haveNameMatching(".*Message")
            .should()
            .resideInAPackage("..Adapters.In.Consumer.Massage")
            .as("message classes should reside inside their corresponding package");

    @ArchTest
    public static final ArchRule should_be_suffixed_mapper = classes()
            .that()
            .resideInAPackage("..Mapper")
            .should()
            .haveSimpleNameEndingWith("Mapper")
            .orShould()
            .haveSimpleNameEndingWith("MapperImpl");

}

