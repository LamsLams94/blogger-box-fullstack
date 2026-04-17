import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { PostService } from '../../services/post.service';
import { CategoryService } from '../../services/category.service';
import { Category } from '../../models/category';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-add-post',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule], // <-- Remplacement de FormsModule par ReactiveFormsModule
  templateUrl: './add-post.component.html'
})
export class AddPostComponent implements OnInit {
  categories: Category[] = [];
  postForm!: FormGroup;

  private fb = inject(FormBuilder);
  private postService = inject(PostService);
  private categoryService = inject(CategoryService);
  router = inject(Router);

  ngOnInit() {
    // Initialisation des Reactive Forms avec les règles du cours
    this.postForm = this.fb.group({
      title: ['', [Validators.required, Validators.minLength(5), Validators.maxLength(150)]],
      categoryId: ['', [Validators.required]],
      content: ['', [Validators.required, Validators.maxLength(2500)]]
    });

    this.categoryService.getAll().subscribe(data => this.categories = data);
  }

  // Getters pour faciliter l'accès dans le HTML (comme page 18 du cours)
  get title() { return this.postForm.get('title'); }
  get categoryId() { return this.postForm.get('categoryId'); }
  get content() { return this.postForm.get('content'); }

  onSubmit() {
    // Vérification de la validité du formulaire (Consigne Toast erreur)
    if (this.postForm.invalid) {
      // Marque tous les champs comme "touchés" pour forcer l'affichage des erreurs en rouge
      this.postForm.markAllAsTouched();
      
      const Toast = Swal.mixin({
        toast: true,
        position: "top-end",
        showConfirmButton: false,
        timer: 3000,
        timerProgressBar: true
      });
      Toast.fire({
        icon: "error",
        title: "Please review your post"
      });
      return;
    }

    // Si valide, on envoie au backend
    const formValues = this.postForm.value;
    this.postService.create(formValues.title, formValues.content, formValues.categoryId).subscribe({
      next: () => {
        const Toast = Swal.mixin({
          toast: true,
          position: "top-end",
          showConfirmButton: false,
          timer: 3000,
          timerProgressBar: true
        });
        Toast.fire({
          icon: "success",
          title: "Post Submitted Successfully"
        }).then(() => {
          this.router.navigate(['/']); // Redirection
        });
      },
      error: () => {
        Swal.fire('Erreur', 'Impossible de publier l\'article.', 'error');
      }
    });
  }
}