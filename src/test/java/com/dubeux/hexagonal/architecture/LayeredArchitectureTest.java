package com.dubeux.hexagonal.architecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

@AnalyzeClasses(packages = "com.dubeux.hexagonal", importOptions = ImportOption.DoNotIncludeTests.class)
public class LayeredArchitectureTest {

    @ArchTest
    public static final ArchRule layered_architecture_test = layeredArchitecture()
            .consideringAllDependencies()
            .layer("AdaptersIn").definedBy("..Adapters.In..")
            .layer("AdaptersOut").definedBy("..Adapters.Out..")
            .layer("UseCase").definedBy("..Application.Core.Usecase..")
            .layer("PortsIn").definedBy("..Application.Ports.In..")
            .layer("PortsOut").definedBy("..Application.Ports.Out..")
            .layer("Config").definedBy("..Config..")
            .whereLayer("AdaptersIn").mayOnlyBeAccessedByLayers("Config")
            .whereLayer("AdaptersOut").mayOnlyBeAccessedByLayers("Config")
            .whereLayer("UseCase").mayOnlyBeAccessedByLayers("Config")
            .whereLayer("PortsIn").mayOnlyBeAccessedByLayers("UseCase","AdaptersIn")
            .whereLayer("PortsOut").mayOnlyBeAccessedByLayers("UseCase","AdaptersOut")
            .whereLayer("Config").mayNotBeAccessedByAnyLayer();

}
