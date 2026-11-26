void main() {
    printAndEvaluate("/home/user/../documents/./reports/");
    printAndEvaluate("/a/b/c");
    printAndEvaluate("/a//b///c/");
    printAndEvaluate("/a/b/../../c");
    printAndEvaluate("/../../home");
    printAndEvaluate("/../home");
    printAndEvaluate("/a/./b/../c");
    printAndEvaluate("/a/.../b");
    printAndEvaluate("/");
    printAndEvaluate("/a/..");
}

public static void printAndEvaluate(String input) {
    System.out.println(input + " -> " + normalize(input));
}

private static String normalize(final String input) {
    Deque<String> stack = new ArrayDeque<>();
    final String[] folders = input.split("/");

    for (String folder : folders) {
        if (folder.isEmpty() || folder.equals(".")){
            continue;
        }
        if(folder.equals("..") && !stack.isEmpty()){
            stack.pollLast();
        }
        else if (!folder.equals("..")){
                stack.offerLast(folder);
        }
    }

    if (stack.isEmpty()){
        return "/";
    }
return "/"+ String.join("/", stack);
}