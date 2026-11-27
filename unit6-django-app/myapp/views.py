from django.http import HttpResponse

def home(request):
    return HttpResponse("Hello from myapp inside mysite Django project!")
