import { bootstrapApplication } from "@angular/platform-browser";
import { provideRouter } from "@angular/router";
import { AppComponent } from "./app";
import { routes } from "./routes";

bootstrapApplication(AppComponent, {
  providers: [
    provideRouter(routes),
  ]
});