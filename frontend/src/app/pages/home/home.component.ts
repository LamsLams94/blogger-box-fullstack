import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PostService } from '../../services/post.service';
import { Post } from '../../models/post';
import { PostListItemComponent } from '../../components/post-list-item/post-list-item.component';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, PostListItemComponent],
  templateUrl: './home.component.html'
})
export class HomeComponent implements OnInit {
  posts: Post[] = [];
  private postService = inject(PostService);

  ngOnInit(): void {
    this.postService.getAll().subscribe(data => this.posts = data);
  }
}