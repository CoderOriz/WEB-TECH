# Unit 6: Create a Django Application (Module) Within a Project

## Aim
To create a Django application (`myapp`) inside a Django project (`mysite`) and serve a view via URL routing.

## Theory (Key Points)
- **Django Project vs. App:** A *project* (`mysite`) holds global settings and root URLs; an *app* (`myapp`) is a reusable module encapsulating a specific feature (models, views, URLs).
- **MTV Architecture:** Django follows **Model–Template–View** (`models.py` for DB schema, `views.py` for request logic, templates for HTML).
- **Registration:** Every app must be listed in `INSTALLED_APPS` in `settings.py` and wired into `mysite/urls.py` via `include()`.

## Procedure
1. Create project & app (already scaffolded here, or via `django-admin startproject mysite` and `python manage.py startapp myapp`).
2. Register `'myapp'` in `mysite/settings.py` (`INSTALLED_APPS`).
3. Define a `Student` model in `myapp/models.py` and a `home` view in `myapp/views.py`.
4. Map `''` to `views.home` in `myapp/urls.py` and include it in `mysite/urls.py`.
5. Run migrations and start the server:
   ```bash
   pip install django
   python manage.py migrate
   python manage.py runserver
   ```

## Example
- Visiting `http://127.0.0.1:8000/` returns:
  `Hello from myapp inside mysite Django project!`

## Conclusion
A modular Django application (`myapp`) was created, registered inside the `mysite` project, and verified via URL routing.
