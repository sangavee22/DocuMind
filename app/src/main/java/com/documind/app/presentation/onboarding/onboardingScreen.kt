
package com.documind.app.presentation.onboarding

// --------------------------------------------------
// 1. IMPORTS
// --------------------------------------------------

// Displays images from drawable resources.
import androidx.compose.foundation.Image

// Sets background colors.
import androidx.compose.foundation.background

// Layout components.
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width

// HorizontalPager allows users to swipe between onboarding pages.
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState

// Shapes used for buttons, indicators and feature icons.
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

// Material 3 UI components.
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

// Compose runtime functions.
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope

// UI alignment and styling.
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Allows us to launch coroutines for animated page navigation.
import kotlinx.coroutines.launch


// --------------------------------------------------
// 2. APP COLORS
// --------------------------------------------------

// Private color variables used only inside this file.
// Keeping colors separate makes UI customization easier.

private val NavyBlue = Color(0xFF101C55)
private val PrimaryPurple = Color(0xFF6542F5)
private val LightPurple = Color(0xFFE7E2FF)
private val SecondaryText = Color(0xFF59627D)


// --------------------------------------------------
// 3. ONBOARDING SCREEN
// --------------------------------------------------

@Composable
fun OnboardingScreen(
    // Callback function provided by the parent screen.
    // It will be called when the user taps Skip or Get Started.
    onGetStarted: () -> Unit
) {

    // rememberPagerState maintains the currently selected page.
    // initialPage = 0 means the first onboarding page appears initially.
    // pageCount tells the Pager how many pages are available.
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { onboardingPages.size }
    )

    // Creates a coroutine scope for launching asynchronous UI operations.
    // We need this to animate the Pager when the Next button is clicked.
    val coroutineScope = rememberCoroutineScope()

    // Gets the currently visible onboarding page.
    val currentPage = pagerState.currentPage

    // Checks whether the user has reached the final onboarding page.
    // lastIndex returns the index of the last item in the list.
    val isLastPage = currentPage == onboardingPages.lastIndex


    // --------------------------------------------------
    // 4. MAIN SCREEN LAYOUT
    // --------------------------------------------------

    Column(
        modifier = Modifier
            .fillMaxSize() // Occupies the entire available screen.
            .background(Color(0xFFFAF9FF)) // Light lavender background.
            .statusBarsPadding() // Avoids overlapping the status bar.
            .navigationBarsPadding() // Avoids overlapping bottom navigation.
            .padding(horizontal = 24.dp), // Adds left and right spacing.
    ) {


        // --------------------------------------------------
        // 5. APP BRANDING
        // --------------------------------------------------

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),

            // Aligns the logo and app name horizontally at the center.
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Temporary brand symbol.
            Text(
                text = "✦",
                color = PrimaryPurple,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )

            // Application name.
            Text(
                text = "DocuMind",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = NavyBlue
            )
        }


        // --------------------------------------------------
        // 6. ONBOARDING PAGER
        // --------------------------------------------------

        HorizontalPager(

            // Connects the Pager to the state object.
            state = pagerState,

            modifier = Modifier
                .weight(1f) // Uses remaining vertical screen space.
                .fillMaxWidth()

        ) { page ->

            // Retrieves the data for the currently displayed page.
            // For example:
            // page 0 = Document Management
            // page 1 = AI Summaries
            // page 2 = Document Chat

            val onboardingPage = onboardingPages[page]


            // Each onboarding page uses the same reusable layout.
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 12.dp),

                horizontalAlignment = Alignment.CenterHorizontally,

                // Arranges the content vertically around the center.
                verticalArrangement = Arrangement.Center
            ) {


                // --------------------------------------------------
                // 7. ONBOARDING ILLUSTRATION
                // --------------------------------------------------

                Image(

                    // Loads the image from the drawable resource.
                    painter = painterResource(
                        id = onboardingPage.image
                    ),

                    // Accessibility description for screen readers.
                    contentDescription = onboardingPage.title,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(24.dp)),

                    // Maintains the original image proportions.
                    contentScale = ContentScale.Fit
                )


                Spacer(modifier = Modifier.height(20.dp))


                // --------------------------------------------------
                // 8. ONBOARDING TITLE
                // --------------------------------------------------

                Text(
                    text = onboardingPage.title,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyBlue,
                    textAlign = TextAlign.Center,
                    lineHeight = 34.sp
                )


                Spacer(modifier = Modifier.height(12.dp))


                // --------------------------------------------------
                // 9. ONBOARDING DESCRIPTION
                // --------------------------------------------------

                Text(
                    text = onboardingPage.description,
                    fontSize = 16.sp,
                    color = SecondaryText,
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )


                Spacer(modifier = Modifier.height(22.dp))


                // --------------------------------------------------
                // 10. FEATURE LIST
                // --------------------------------------------------

                // Iterates through the feature list of the current page.
                // Each feature gets its own Row containing an icon and text.

                onboardingPage.features.forEach { feature ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // Circular purple checkmark icon.
                        Box(
                            modifier = Modifier
                                .size(23.dp)
                                .clip(CircleShape)
                                .background(PrimaryPurple),

                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = "✓",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }


                        // Adds spacing between the checkmark and feature text.
                        Spacer(modifier = Modifier.width(12.dp))


                        // Displays the current feature description.
                        Text(
                            text = feature,
                            fontSize = 14.sp,
                            color = NavyBlue
                        )
                    }
                }
            }
        }


        // --------------------------------------------------
        // 11. PAGE INDICATORS
        // --------------------------------------------------

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 18.dp),

            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Creates one indicator for each onboarding page.
            onboardingPages.indices.forEach { index ->

                Box(
                    modifier = Modifier
                        .padding(horizontal = 5.dp)

                        // Highlights the active page with a larger indicator.
                        .size(
                            if (currentPage == index) {
                                12.dp
                            } else {
                                9.dp
                            }
                        )

                        .clip(CircleShape)

                        // Changes the indicator color based on selected page.
                        .background(
                            if (currentPage == index) {
                                PrimaryPurple
                            } else {
                                LightPurple
                            }
                        )
                )
            }
        }


        // --------------------------------------------------
        // 12. BOTTOM NAVIGATION BUTTONS
        // --------------------------------------------------

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),

            // Places Skip on the left and Next on the right.
            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {


            // --------------------------------------------------
            // 13. SKIP BUTTON
            // --------------------------------------------------

            TextButton(
                // Clicking Skip immediately invokes the callback.
                // Parent screen decides what happens next.
                onClick = onGetStarted
            ) {

                Text(
                    text = "Skip",
                    color = PrimaryPurple,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }


            // --------------------------------------------------
            // 14. NEXT / GET STARTED BUTTON
            // --------------------------------------------------

            Button(

                onClick = {

                    // If the user is on the final page,
                    // proceed to the next application screen.
                    if (isLastPage) {

                        onGetStarted()

                    } else {

                        // Otherwise, move to the next onboarding page.
                        // launch starts a coroutine so the animation
                        // can run without blocking the main UI thread.

                        coroutineScope.launch {

                            pagerState.animateScrollToPage(
                                currentPage + 1
                            )
                        }
                    }
                },

                // Rounded button corners.
                shape = RoundedCornerShape(18.dp),

                // Purple button background.
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryPurple
                ),

                modifier = Modifier.height(54.dp)

            ) {

                // Button text changes depending on the current page.
                Text(
                    text = if (isLastPage) {
                        "Get Started  →"
                    } else {
                        "Next  →"
                    },

                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
