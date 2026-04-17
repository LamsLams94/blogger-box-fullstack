import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Post } from '../models/post';
import { environment } from '../../environments/environment';

export type PostCreateInput = Omit<Post, 'id' | 'createdDate' | 'category'> & { categoryId: string };

@Injectable({
  providedIn: 'root'
})
export class PostService {
  private postsUrl = `${environment.apiUrl}/posts`;

  constructor(private http: HttpClient) { }

  getAll(): Observable<Post[]> {
    return this.http.get<Post[]>(this.postsUrl);
  }

  create(title: string, content: string, categoryId: string): Observable<Post> {
    const payload: PostCreateInput = { title, content, categoryId };
    return this.http.post<Post>(this.postsUrl, payload);
  }
}