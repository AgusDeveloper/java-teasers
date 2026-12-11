import { DatePipe } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { Product } from './product';
import { ProductService } from './product.service';

@Component({
  imports: [DatePipe],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App implements OnInit {
  private readonly productService = inject(ProductService);

  protected products = signal<Product[]>([]);
  protected loading = signal(true);
  protected errorMessage = signal('');

  ngOnInit(): void {
    this.productService.getProducts().subscribe({
      next: (products) => {
        this.products.set(products);
        this.loading.set(false);
      },
      error: () => {
        this.errorMessage.set('Could not load products.');
        this.loading.set(false);
      },
    });
  }
}