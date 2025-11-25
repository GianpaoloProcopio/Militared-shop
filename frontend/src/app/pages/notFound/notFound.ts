import { Component } from "@angular/core";
import { RouterModule } from "@angular/router";
import { CommonModule } from "@angular/common";

@Component({
    selector: "app-not-found",
    standalone: true,
    imports: [RouterModule, CommonModule],
    templateUrl: "./notFound.html",
    styleUrls: ["./notFound.scss"]      
})
export class NotFoundPage {}