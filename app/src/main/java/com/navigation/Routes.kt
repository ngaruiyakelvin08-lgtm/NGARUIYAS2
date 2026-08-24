package com.navigation

sealed class Routes(
    val route: String
) {

    // =====================================================
    // AUTHENTICATION
    // =====================================================

    data object Splash :
        Routes("splash")

    data object Onboarding :
        Routes("onboarding")

    data object Login :
        Routes("login")

    data object Register :
        Routes("register")
    data object SAVED:
        Routes("saved")



    // =====================================================
    // MAIN
    // =====================================================

    data object Home :
        Routes("home")

    data object Explore :
        Routes("explore")

    data object Saved :
        Routes("saved")


    // =====================================================
    // PROPERTY
    // =====================================================

    data object PropertyDetails :
        Routes("property_details/{propertyId}") {

        fun createRoute(
            propertyId: String
        ): String {
            return "property_details/$propertyId"
        }
    }

    data object Passport :
        Routes("passport")

    data object LandExplorer :
        Routes("land_explorer")


    // =====================================================
    // SERVICES / ECOSYSTEM
    // =====================================================

    data object DiasporaCenter :
        Routes("diaspora_center")

    data object ProfessionalNetwork :
        Routes("professional_network")

    data object ServicesEcosystem :
        Routes("services_ecosystem")


    // =====================================================
    // INTELLIGENCE
    // =====================================================

    data object AIAssistant :
        Routes("ai_assistant")


    // =====================================================
    // INVESTMENT
    // =====================================================

    data object InvestmentCenter :
        Routes("investment_center")


    // =====================================================
    // BRAND / STORY
    // =====================================================

    data object WordsThatMoveUs :
        Routes("words_that_move_us")

    data object MyVision :
        Routes("my_vision")

    data object MyJourney :
        Routes("my_journey")
}