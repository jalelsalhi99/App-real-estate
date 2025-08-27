import { Routes } from '@angular/router';
import { IndexComponent } from './index/index/index.component';
import { AboutComponent } from './core/about/about.component';
import { ContactComponent } from './core/contact/contact.component';
import { SigninComponent } from './auth/signin/signin.component';
import { RegisterComponent } from './auth/register/register.component';
import { CarlistingComponent } from './core/carlisting/carlisting.component';
import { CardetailComponent } from './core/cardetail/cardetail.component';
import { CartComponent } from './core/cart/cart.component';
import { noAuthGuard } from './guard/no-auth.guard';
import { authGuard } from './guard/auth.guard';
import { CustomerprofileComponent } from './auth/customerprofile/customerprofile.component';
import { AddofferComponent } from './core/addoffer/addoffer.component';
import { ConversationlistComponent } from './negotiation/conversationlist/conversationlist.component';
import { ConversationComponent } from './negotiation/conversation/conversation.component';
import { VerificationpageComponent } from './auth/verificationpage/verificationpage.component';
import { SubscriptionComponent } from './core/subscription/subscription.component';

export const routes: Routes = [
    {
        path: '',
        component: IndexComponent,
    },
    {
        path: 'about',
        component: AboutComponent,
    },
    {
        path: 'contact',
        component: ContactComponent,
    },
    {
        path: 'signin',
        component: SigninComponent,
        canActivate: [noAuthGuard]
    },
    {
        path: 'register',
        component: RegisterComponent,
        canActivate: [noAuthGuard]
    },
    {
        path: "carlisting",
        component: CarlistingComponent
    },
    {
        path: 'offeretail/:id',
        component: CardetailComponent
    },
    {
        path:"cart",
        component: CartComponent,
        canActivate: [authGuard]
    },
    {
        path:"customerprofile",
        component: CustomerprofileComponent,
        canActivate: [authGuard]
    },
    {
        path: 'addOffer',
        component: AddofferComponent,
        canActivate: [authGuard]
    },
    {
        path: 'conversationlist',
        component: ConversationlistComponent,
        canActivate: [authGuard]
    },
    {
        path: 'conversation/:discussionId/:transactorName',
        component: ConversationComponent,
        canActivate: [authGuard]
    },
    {
        path: 'verificationCode/:email',
        component: VerificationpageComponent
    },
    {
        path: 'subscription',
        component: SubscriptionComponent,
        canActivate: [authGuard]
    }
];
