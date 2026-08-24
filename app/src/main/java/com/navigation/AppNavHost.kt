package com.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.kelvin.ngaruiyas.ui.screens.AIPropertyAssistantScreen
import com.kelvin.ngaruiyas.ui.screens.DiasporaCenterScreen
import com.kelvin.ngaruiyas.ui.screens.ExploreScreen
import com.kelvin.ngaruiyas.ui.screens.HomeScreen
import com.kelvin.ngaruiyas.ui.screens.InvestmentCenterScreen
import com.kelvin.ngaruiyas.ui.screens.LandExplorerScreen
import com.kelvin.ngaruiyas.ui.screens.LoginScreen
import com.kelvin.ngaruiyas.ui.screens.MyJourneyScreen
import com.kelvin.ngaruiyas.ui.screens.MyVisionScreen
import com.kelvin.ngaruiyas.ui.screens.OnboardingScreen
import com.kelvin.ngaruiyas.ui.screens.ProfessionalNetworkScreen
import com.kelvin.ngaruiyas.ui.screens.PropertyDetailsScreen
import com.kelvin.ngaruiyas.ui.screens.PropertyPassportScreen
import com.kelvin.ngaruiyas.ui.screens.RegisterScreen
import com.kelvin.ngaruiyas.ui.screens.SavedScreen
import com.kelvin.ngaruiyas.ui.screens.ServicesEcosystemScreen
import com.kelvin.ngaruiyas.ui.screens.SplashScreen
import com.kelvin.ngaruiyas.ui.screens.WordsThatMoveUsScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.Splash.route
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        // =====================================================
        // 1. SPLASH
        // =====================================================

        composable(
            route = Routes.Splash.route
        ) {
            SplashScreen(
                navController = navController
            )
        }

        // =====================================================
        // 2. ONBOARDING
        // =====================================================

        composable(
            route = Routes.Onboarding.route
        ) {
            OnboardingScreen(
                navController = navController
            )
        }

        // =====================================================
        // 3. LOGIN
        // =====================================================

        composable(
            route = Routes.Login.route
        ) {
            LoginScreen(
                navController = navController
            )
        }

        // =====================================================
        // 4. REGISTER
        // =====================================================

        composable(
            route = Routes.Register.route
        ) {
            RegisterScreen(
                navController = navController
            )
        }

        // =====================================================
        // 5. HOME
        // =====================================================

        composable(
            route = Routes.Home.route
        ) {
            HomeScreen(
                navController = navController
            )
        }

        // =====================================================
        // 6. EXPLORE
        // =====================================================

        composable(
            route = Routes.Explore.route
        ) {
            ExploreScreen(
                navController = navController
            )
        }

        // =====================================================
        // 7. PROPERTY DETAILS
        // =====================================================

        composable(
            route = Routes.PropertyDetails.route,
            arguments = listOf(
                navArgument("propertyId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val propertyId =
                backStackEntry.arguments
                    ?.getString("propertyId")
                    ?: ""

            PropertyDetailsScreen(
                navController = navController,
                propertyId = propertyId
            )
        }

        // =====================================================
        // 8. PROPERTY PASSPORT
        // =====================================================

        composable(
            route = Routes.Passport.route
        ) {
            PropertyPassportScreen(
                navController = navController
            )
        }

        // =====================================================
        // 9. LAND EXPLORER
        // =====================================================

        composable(
            route = Routes.LandExplorer.route
        ) {
            LandExplorerScreen(
                navController = navController
            )
        }

        // =====================================================
        // 10. DIASPORA CENTER
        // =====================================================

        composable(
            route = Routes.DiasporaCenter.route
        ) {
            DiasporaCenterScreen(
                navController = navController
            )
        }

        // =====================================================
        // 11. PROFESSIONAL NETWORK
        // =====================================================

        composable(
            route = Routes.ProfessionalNetwork.route
        ) {
            ProfessionalNetworkScreen(
                navController = navController
            )
        }

        // =====================================================
        // 12. AI ASSISTANT
        // =====================================================

        composable(
            route = Routes.AIAssistant.route
        ) {
            AIPropertyAssistantScreen(
                navController = navController
            )
        }

        // =====================================================
        // 13. INVESTMENT CENTER
        // =====================================================

        composable(
            route = Routes.InvestmentCenter.route
        ) {
            InvestmentCenterScreen(
                navController = navController
            )
        }

        // =====================================================
        // 14. SERVICES ECOSYSTEM
        // =====================================================

        composable(
            route = Routes.ServicesEcosystem.route
        ) {
            ServicesEcosystemScreen(
                navController = navController
            )
        }

        // =====================================================
        // 15. WORDS THAT MOVE US
        // =====================================================

        composable(
            route = Routes.WordsThatMoveUs.route
        ) {
            WordsThatMoveUsScreen(
                navController = navController
            )
        }

        // =====================================================
        // 16. MY VISION
        // =====================================================

        composable(
            route = Routes.MyVision.route
        ) {
            MyVisionScreen(
                navController = navController
            )
        }
        composable(
            route = Routes.Saved.route
        ) {
            SavedScreen(
                navController = navController
            )
        }

        // =====================================================
        // 17. MY JOURNEY
        // =====================================================

        composable(
            route = Routes.MyJourney.route
        ) {
            MyJourneyScreen(
                navController = navController
            )
        }
    }
}