# Java-Core_Java — Codebase Mind Map

This document is a visual index of the repository's Java source code. The mind map is generated from the GitHub source tree and lists the Java classes under their current package folders.

## Repository snapshot

| Metric | Count |
|---|---:|
| Java source files | **972** |
| Java packages | **118** |
| `com.sid` source files | **643** |
| `org.references` source files | **329** |

The diagram includes every `.java` file under `src/main/java` at the time of generation. Folder labels include their descendant class counts; file leaves use their actual source filenames.

## Full Java source mind map

> Follow the branches from the repository root to a package folder, then read the class filenames beneath it. The package hierarchy matches the source directory hierarchy.

```mermaid
mindmap
  root((Java-Core_Java))
    Java_Source_972_classes
      com_643
        sid_643
          algorithm_14
            backtracking_1
              NQueens.java
            dynamic_programming_2
              CoinChangeMinimumCoins.java
              LongestCommonSubsequence.java
            graph_1
              DijkstraShortestPath.java
            greedy_1
              ActivitySelection.java
            recursion_1
              GenerateSubsets.java
            security_6
              encryption_decryption_6
                AESExample.java
                BlowfishExample.java
                DESExample.java
                MD5Example.java
                RSAExample.java
                SHA256Example.java
            sliding_window_1
              MaximumSumSubarrayK.java
            two_pointers_1
              TwoSumSortedArray.java
          basic_programs_26
            Anagram.java
            ArmstrongNumber.java
            CharacterFrequency.java
            CountDigits.java
            CountVowelsAndConsonants.java
            EvenOddNumber.java
            Factorial.java
            Fibonacci.java
            FibonacciSeries.java
            FirstNonRepeatingCharacter.java
            GcdAndLcm.java
            LargestOfThree.java
            LeapYear.java
            PalindromeNumber.java
            PalindromeString.java
            PerfectNumber.java
            PowerOfNumber.java
            PrimeFactors.java
            PrimeNumber.java
            PrimeNumberInRange.java
            RemoveWhitespace.java
            ReverseNumber.java
            ReverseString.java
            SecondLargestNumber.java
            SumOfDigits.java
            SwapNumbersWithoutThirdVariable.java
          collection_framework_47
            array_16
              ArrayOperations.java
              ArraySort.java
              ArraySum.java
              FindDuplicates.java
              IntersectionArrays.java
              KthLargestElement.java
              KthSmallestElement.java
              LargestElement.java
              MergeArrays.java
              MissingNumber.java
              RemoveDuplicates.java
              ReverseArray.java
              RotateArray.java
              SearchElement.java
              SecondLargest.java
              UnionArrays.java
            iteration_1
              IteratorModificationExample.java
            list_14
              ArrayListDemo.java
              ArrayToListExample.java
              ListAccessExample.java
              ListClearExample.java
              ListContainsExample.java
              ListEmptyExample.java
              ListExample.java
              ListImplementationsExample.java
              ListIterationExample.java
              ListIteratorExample.java
              ListModificationExample.java
              ListRemoveExample.java
              ListSizeExample.java
              RemoveDuplicateInArraylist.java
            map_11
              ConcurrentHashMapExample.java
              CustomHashMapMain.java
              MapDemo1.java
              MapDemo2.java
              MapDemo3.java
              MapDemo4.java
              MapDemo5.java
              MapDemo6.java
              MapDemo7.java
              MapFunctionalOperationsExample.java
              MapImplementationsExample.java
            queue_2
              BlockingQueueExample.java
              QueueImplementationsExample.java
            set_2
              SetImplementationsExample.java
              SortedSetOperationsExample.java
            utility_1
              CollectionsUtilityExample.java
          common_2
            model_2
              Employee.java
              Student.java
          comparable_and_comparator_1
            EmployeeSortingExample.java
          conversions_30
            BinaryToDecimal.java
            CelsiusToFahrenheit.java
            CelsiusToKelvin.java
            CentimetersToInches.java
            DecimalToBinary.java
            DecimalToHexadecimal.java
            FahrenheitToCelsius.java
            FahrenheitToKelvin.java
            FeetToMeters.java
            GallonsToLiters.java
            HexadecimalToDecimal.java
            HoursToMinutes.java
            InchesToCentimeters.java
            InchesToMeters.java
            KelvinToCelsius.java
            KelvinToFahrenheit.java
            KilogramsToPounds.java
            KilometersToMiles.java
            KphToMph.java
            LitersToGallons.java
            MetersToFeet.java
            MetersToInches.java
            MilesToKilometers.java
            MinutesToHours.java
            MphToKph.java
            OuncesToPounds.java
            PoundsToKilograms.java
            PoundsToOunces.java
            SquareFeetToSquareMeters.java
            SquareMetersToSquareFeet.java
          data_structure_24
            graph_1
              GraphTraversal.java
            linkedlist_1
              SinglyLinkedList.java
            queue_6
              ArrayBlockingQueueExample.java
              CircularQueue.java
              ConcurrentLinkedQueueExample.java
              DequeExample.java
              LinkedListQueueExample.java
              PriorityQueueExample.java
            searching_5
              BinarySearch.java
              ExponentialSearch.java
              InterpolationSearch.java
              JumpSearch.java
              LinearSearch.java
            sorting_9
              BubbleSort.java
              CountingSort.java
              HeapSort.java
              InsertionSort.java
              MergeSort.java
              QuickSort.java
              RadixSort.java
              SelectionSort.java
              ShellSort.java
            stack_1
              ArrayStack.java
            tree_1
              BinarySearchTree.java
          database_operations_10
            BatchInsertExample.java
            CallableStatementExample.java
            DatabaseConnection.java
            JdbcCrudOperations.java
            JdbcMetadataExample.java
            JdbcPaginationExample.java
            MySQLConnection.java
            PostgreSQLConnection.java
            PreparedStatementExample.java
            TransactionManagementExample.java
          date_operations_26
            AddSubtractDate.java
            AddSubtractTime.java
            CalculateAge.java
            CompareDates.java
            ConvertToSqlDate.java
            CurrentDateTime.java
            DateComparison.java
            DateDetails.java
            DateDifference.java
            DateRangeOverlap.java
            DateTimestampConversion.java
            DateToISO8601.java
            DaysBetweenDates.java
            DaysInMonth.java
            FirstLastDayOfMonth.java
            FormatDate.java
            LeapYearCheck.java
            LocalDateTimeToZonedDateTime.java
            NextPreviousFriday.java
            ParseDate.java
            ParseISO8601.java
            SpecificTimeZone.java
            StartEndOfDay.java
            TimeZoneAll.java
            TimeZoneExample.java
            WeeksBetweenDates.java
          design_pattern_2
            creational_pattern_2
              singleton_2
                Singleton.java
                Singleton1.java
          enum_operations_4
            DayOfWeekExample.java
            EnumWithAbstractMethodExample.java
            EnumWithFieldsAndMethodsExample.java
            EnumWithMethodsExample.java
          external_librabry_17
            apache_common_lang3_17
              array_utils_1
                ArrayUtilsDemo.java
              class_utils_1
                ClassUtilsDemo.java
              date_utils_1
                DateUtilsDemo.java
              enum_utils_2
                EnumUtilsDemo.java
                MyEnum.java
              multiple_return_value_7
                MultipleReturnValue.java
                Order.java
                OrderService.java
                PaymentDetails.java
                PaymentService.java
                ShippingDetails.java
                UserProfileService.java
              number_utils_1
                NumberUtilsDemo.java
              object_utils_1
                ObjectUtilsDemo.java
              random_string_utils_1
                RandomStringUtilsDemo.java
              string_utils_1
                StringUtilsDemo.java
              validate_1
                ValidateDemo.java
          file_handling_2
            FileReadWrite.java
            SortATextFile.java
          find_output_8
            FindOutput1.java
            FindOutput2.java
            FindOutput3.java
            FindOutput4.java
            FindOutput5.java
            FindOutput6.java
            FindOutput7.java
            FindOutput8.java
          generators_2
            GenerateCustomerData.java
            GenerateEmployeeData.java
          hackerrank_18
            ArrayManipulation.java
            BalancedBrackets.java
            DNSCache.java
            FizzBuzz.java
            FrequencyQueries.java
            HourglassSum.java
            LeftRotation.java
            LongestSubstringWithKDistinctCharacters.java
            MinimumSwaps2.java
            MinimumWindowSubstring.java
            NewYearChaos.java
            SecondHighestNumber.java
            SherlockAndAnagrams.java
            SparseArrays.java
            SumOfKPrimeNumbers.java
            TotalExecutionTime.java
            ValidAnagramCheck.java
            ZigzagTraversal.java
          interview_questions_63
            AnyMatchExample.java
            AverageUsingStreams.java
            BalancedBrackets.java
            BinaryTreeLevelOrderTraversal.java
            CartesianProduct.java
            CharacterAndWordOccurrences.java
            CinemaBookingSystem.java
            ClimbingStairs.java
            ConcatenateStringsUsingReduce.java
            ConvertStringsToUpperCase.java
            ConvertWordsToNumber.java
            CountAlphabetCharacters.java
            CumulativeSum.java
            DailyTemperatures.java
            EmployeeStreamOperations.java
            FilterEmployeesUsingPredicate.java
            FilterValidIntegers.java
            FindCommonElementsInArrays.java
            FindConsecutiveRepeatingCharacters.java
            FindDuplicateNumbers.java
            FindFruitOccurrencePositions.java
            FindLargestNumberInArray.java
            FindMedian.java
            FindNthHighestNumberInArray.java
            FindRepeatedCharacters.java
            FindSecondLargestNumberInArray.java
            FirstNonRepeatingCharacter.java
            FlattenAndSortNestedListDescending.java
            GeneratePowerSet.java
            GroupEmployeesByDepartment.java
            GroupStringsByLength.java
            HighestAndSecondHighestEmployeeSalary.java
            HighestOddNumberSubstring.java
            IncreaseSalaryAndFilterEmployees.java
            Java8StreamOperations.java
            LFUCache.java
            LongestSubstring.java
            LongestSubstringWithoutRepeatingCharacters.java
            MinimumUniqueCharacterSubstrings.java
            MinMaxUsingStreams.java
            MissingNumber.java
            MoveSmallestCharacterToFront.java
            MoveZerosToEnd.java
            NthHighestEmployeeSalary.java
            PalindromeStringAndNumber.java
            ProductFeatureStreamOperations.java
            RemoveDuplicatesUsingStreams.java
            ReverseEachWord.java
            SearchInSorted2DMatrix.java
            SortArrayAscending.java
            SortArrayDescending.java
            SortCharactersByFrequency.java
            SortEmployeesByNameAndDob.java
            SortEmployeesUsingComparator.java
            StableThresholdSplit.java
            StockMaximumProfit.java
            SumOfDigitsInIntegerArray.java
            SumUsingStreams.java
            ThreeSum.java
            TopKFrequentSearchKeywords.java
            TopPerformingStudents.java
            TopThreeHighestPaidEmployeesByDepartment.java
            TwoSum.java
          java_basic_concepts_21
            string_21
              AnagramStringsExample.java
              CharacterFrequencyExample.java
              CustomStringPool.java
              FirstNonRepeatingCharacterExample.java
              LongestPalindromicSubstringExample.java
              LongestSubstringWithoutRepeatingCharacters.java
              RemoveDuplicateCharactersExample.java
              ReverseStringExample.java
              StringBuilderVsStringBufferExample.java
              StringComparisonExample.java
              StringCompressionExample.java
              StringExample1.java
              StringImmutabilityExample.java
              StringJoinerExample.java
              StringMethodsExample.java
              StringPalindromeExample.java
              StringPoolExample.java
              StringRegexValidationExample.java
              StringRotationExample.java
              UnicodeCodePointExample.java
              WordFrequencyExample.java
          java17_9
            features_9
              api_1
                JdkApiEnhancementsExample.java
              collections_1
                CollectionFactoryMethodsExample.java
              concurrency_1
                CompletableFutureEnhancementsExample.java
              language_5
                PatternMatchingInstanceofExample.java
                RecordsExample.java
                SealedClassesExample.java
                SwitchExpressionsExample.java
                TextBlocksExample.java
              streams_1
                StreamEnhancementsExample.java
          java21_20
            features_20
              AdvancedDateTimeExample.java
              ConcurrentAPICallsExample.java
              CopyOfExample.java
              DefaultMethodExample.java
              ForeignAPIExample.java
              HttpClientExample.java
              JSONToRecordExample.java
              NullHandlingSwitch.java
              PatternMatchingSwitchExample.java
              RandomGeneratorExample.java
              RecordPatternExample.java
              SecureRandomGeneratorExample.java
              SequencedCollectionExample.java
              SequencedMapExample.java
              StringEnhancementsExample.java
              StripIndentExample.java
              StructuredConcurrencyExample.java
              ThreadAPIExample.java
              VirtualThreadFibonacci.java
              VirtualThreadsExample.java
          java8_99
            features_99
              collectors_1
                CollectorsExample.java
              completablefuture_1
                CompletableFutureExample.java
              datetime_12
                AvailableZoneIds.java
                CreateDateTime.java
                DateTimeAdding.java
                DateTimeFormatting.java
                DateTimeParsing.java
                DayOfWeekExample.java
                DaysBetweenDates.java
                DurationExample.java
                InstantExample.java
                LocalDateExample.java
                PeriodExample.java
                TimeZoneConversion.java
              defaultmethods_2
                DefaultMethodExample.java
                MyInterface.java
              functionalinterface_7
                BiFunctionExample.java
                ConsumerExample.java
                FunctionalInterface1.java
                FunctionalInterface2.java
                FunctionExample.java
                PredicateExample.java
                SupplierExample.java
              lambda_4
                LambdaExpression1.java
                LambdaExpression2.java
                LambdaExpression3.java
                LambdaSort.java
              methodreference_2
                ConstructorReference.java
                MethodReferenceExample.java
              optional_13
                CombiningOptional.java
                CreatingOptional.java
                Optional1.java
                Optional2.java
                OptionalExample.java
                OptionalFilter.java
                OptionalFromList.java
                OptionalIsPresent.java
                OptionalMapFlatMap.java
                OptionalNullHandling.java
                OptionalOfNullable.java
                OptionalOrElse.java
                OptionalOrElseThrow.java
              parallelstreams_1
                ParallelStreamExample.java
              stream_56
                basics_47
                  AllMatch.java
                  AnyMatch.java
                  CheckPresenceInStrings.java
                  CollectEvenNumbers.java
                  CollectToSet.java
                  ConcatenateStrings.java
                  ConvertToUpperCase.java
                  CountElements.java
                  CountMatching.java
                  FibonacciSequence.java
                  FilterAndMap.java
                  FilterEvenNumbers.java
                  FindAverage.java
                  FindDistinctElements.java
                  FindEvenNumberFromListUsingStream.java
                  FindFirstMatching.java
                  FindMaxMinNumberFromListUsingStream.java
                  FindMaxMinValue.java
                  FindMinValue.java
                  FlatMapExample.java
                  GenerateRandomNumbers.java
                  GroupByExample.java
                  GroupByLength.java
                  InfiniteNaturalNumbers.java
                  IntToString.java
                  ListOfCharactersToString.java
                  ListOfSquares.java
                  ListToMap.java
                  LongestString.java
                  MaxNumberUsingStream.java
                  PartitionList.java
                  PrimeNumbers.java
                  ProductOfNumbers.java
                  RemoveDuplicates.java
                  SecondLargest.java
                  SeqParallelSortUsingStream.java
                  ShortestWord.java
                  SkipAndLimit.java
                  SortListUsingStream.java
                  SortStrings.java
                  StreamJoining.java
                  StreamPeek.java
                  StreamSummarizing.java
                  StringLengths.java
                  SumOfIntegers.java
                  SumOfSquares.java
                  WordFrequency.java
                StreamFunctionality.java
                StreamOperations1.java
                StreamOperations2.java
                StreamOperations3.java
                StreamOperations4.java
                StreamOperations5.java
                StreamOperations6.java
                StreamOperations7.java
                StreamOperations8.java
          leetcode_53
            easy_12
              FindIndexOfFirstOccurrenceInString_28.java
              FizzBuzz_412.java
              LongestCommonPrefix_14.java
              MergeTwoSortedLists_21.java
              PalindromeNumber_9.java
              RemoveDuplicatesFromSortedArray_26.java
              RemoveElement_27.java
              RomanToInteger_13.java
              SearchInsertPosition_35.java
              SingleNumber_136.java
              TwoSum_1.java
              ValidParentheses_20.java
            hard_11
              FirstMissingPositive_41.java
              LongestValidParentheses_32.java
              MedianOfTwoSortedArrays_4.java
              MergeKSortedLists_23.java
              RegularExpressionMatching_10.java
              ReverseNodesInKGroup_25.java
              SlidingWindowMaximum_239.java
              SubstringWithConcatenationOfAllWords_30.java
              SudokuSolver_37.java
              TrappingRainWater_42.java
              WildcardMatching_44.java
            medium_30
              AddTwoNumbers_2.java
              CombinationSum_39.java
              CombinationSumII_40.java
              ContainerWithMostWater_11.java
              CountAndSay_38.java
              DivideTwoIntegers_29.java
              FindFirstAndLastPositionOfElementInSortedArray_34.java
              FourSum_18.java
              GenerateParentheses_22.java
              GroupAnagrams_49.java
              IntegerToRoman_12.java
              JumpGameII_45.java
              LetterCombinationsOfPhoneNumber_17.java
              LongestPalindromicSubstring_5.java
              LongestSubstringWithoutRepeatingCharacters_3.java
              MultiplyStrings_43.java
              NextPermutation_31.java
              Permutations_46.java
              PermutationsII_47.java
              PowXN_50.java
              RemoveNthNodeFromEndOfList_19.java
              ReverseInteger_7.java
              RotateImage_48.java
              SearchInRotatedSortedArray_33.java
              StringToInteger_8.java
              SwapNodesInPairs_24.java
              ThreeSum_15.java
              ThreeSumClosest_16.java
              ValidSudoku_36.java
              ZigzagConversion_6.java
          multithreading_36
            basics_7
              DaemonThreadExample.java
              InterruptionExample.java
              RunnableExample.java
              ThreadCreationExample.java
              ThreadLifecycleExample.java
              UncaughtExceptionHandlerExample.java
              WaitSleepMethodDemo.java
            concurrentcollections_1
              ConcurrentMapExample.java
            coordination_5
              BlockingQueueProducerConsumerExample.java
              CountDownLatchExample.java
              CyclicBarrierExample.java
              PhaserExample.java
              SemaphoreExample.java
            executors_4
              ScheduledExecutorExample.java
              ThreadPoolExample.java
              ThreadPoolExecutorExample.java
              ThreadPoolRejectionPolicyExample.java
            forkjoin_1
              ForkJoinPoolExample.java
            futures_5
              CallableFutureExample.java
              CompletableFutureCombineExample.java
              CompletableFutureCompositionExample.java
              CompletableFutureExample.java
              FutureCancellationAndTimeoutExample.java
            locks_5
              ConditionLockExample.java
              DeadlockPreventionExample.java
              ReadWriteLockExample.java
              ReentrantLockExample.java
              StampedLockExample.java
            synchronization_6
              AtomicCounterExample.java
              PrintEvenOddNumberUsingThread.java
              SynchronizedBlockExample.java
              SynchronizedCounterExample.java
              ThreadLocalExample.java
              VolatileFlagExample.java
            virtualthreads_2
              VirtualThreadPerTaskExecutorExample.java
              VirtualThreadsExample.java
          patterns_7
            Pattern1.java
            Pattern2.java
            Pattern3.java
            Pattern4.java
            Pattern5.java
            Pattern6.java
            Pattern7.java
          regular_expressions_16
            CreditCardValidator.java
            DateExtractor.java
            DateValidator.java
            EmailValidator.java
            HTMLTagExtractor.java
            HyperlinkExtractor.java
            IPAddressValidator.java
            KeyValuePairExtractor.java
            NumberExtractor.java
            OnlyDigitsChecker.java
            PasswordValidator.java
            PhoneNumberValidator.java
            RemoveCharactersFromString.java
            ReplaceDigits.java
            SplitByWhitespace.java
            WordsStartingWithLetter.java
          solid_principles_26
            dip_4
              BankCard.java
              CreditCard.java
              DebitCard.java
              ShoppingMall.java
            isp_5
              CashBackManager.java
              GooglePay.java
              Paytm.java
              Phonepe.java
              UPIPayments.java
            lsp_9
              solution_5
                Instagram.java
                PostMediaManager.java
                SocialMedia.java
                SocialVideoCallManager.java
                WhatsApp.java
              Facebook.java
              Instagram.java
              SocialMedia.java
              Whatsapp.java
            ocp_4
              EmailNotificationService.java
              MobileNotificationService.java
              Notificationservice.java
              WhatsAppNotificationService.java
            srp_4
              BankService.java
              LoanService.java
              NotificationService.java
              PrinterService.java
          string_operations_9
            CharacterFrequency.java
            FindStringLenWithoutLengthFunction.java
            ReplaceCharacter.java
            ReverseString.java
            StringOperations.java
            StringReverse.java
            StringRotation.java
            StringSwap.java
            TrimString.java
          switch_case_4
            SwitchCaseEnumExample.java
            SwitchCaseExample.java
            SwitchCaseExpression.java
            SwitchCaseStringExample.java
          tricky_programs_40
            AddElementToArray.java
            CopyArrayElements.java
            CountFrequencyOfElement.java
            CountOfCharacterInString.java
            CountOfGivenCharInString.java
            CountOfGivenWordInString.java
            CountOfWordInString.java
            CountPairsWithKDifference.java
            CountUniqueCharactersInString.java
            FarthestElementFromZero.java
            FindLargestNumber.java
            FindLargestNumberUsingRecursion.java
            FindMissingNumber.java
            FirstNonRepeatingCharacter.java
            IndianCurrencyIdentifier.java
            LongestSubstringWithoutRepeating.java
            MatrixRotation.java
            MaxSubArray.java
            MedianOfTwoSortedArrays.java
            MergeIntervals.java
            MinimumHopsToReachTop.java
            MissingNumberInList.java
            PrintFirstHundredPrimeNumbers.java
            PrintFirstRepeatingElement.java
            PrintHelloWorldWithoutSemicolon.java
            PrintLongestString.java
            PrintOneToHundred.java
            PrintOneToHundredUsingRecursion.java
            PrintSubsetOfGivenSum.java
            RearrangeArray.java
            RemoveDupValueFromHashMap.java
            RemoveLeadingZeroFromString.java
            ReturnStringComparison.java
            ReverseNumber.java
            ReverseWordInString.java
            StairClimb.java
            SumOfNumberToSingleDigit.java
            SumOfPrimeNumbers.java
            TrappingRainWater.java
            WordLadder.java
          utility_7
            DateTimeUtil.java
            FileUtil.java
            JsonUtil.java
            NullSafeUtil.java
            PasswordUtil.java
            RandomUtil.java
            RetryUtil.java
      org_329
        references_329
          arrays_19
            ArrayListSpliterator.java
            ArrayListToArrayConversion.java
            Arrays.java
            ArraysBinarySearch.java
            ArraysBinarySearch2.java
            ArraysClass.java
            ArraysCloning.java
            ArraysComparision.java
            ArraysComparisionDeepEquals.java
            ArraysCopyOf.java
            ArrayVsArrayList.java
            ClassObjectsArrays.java
            JaggedArray.java
            MergeArrays.java
            MultidimensionalArray.java
            package-info.java
            ParallelSort.java
            ParallelSortUsingSeries.java
            ReflectionArrayClass.java
          basics_36
            ArrayBlockingQueueAdd.java
            ArrayBlockingQueuePut.java
            BinarySearch.java
            BinarySearchCollections.java
            BlankFinal.java
            BoundedTypesGenerics.java
            BoundedTypesGenerics02.java
            CurryingFunctions.java
            EnumConstructorExample.java
            EnumDemo01.java
            EnumDemo02.java
            EnumDemo03.java
            EnumDemo04.java
            InstanceofOperator.java
            InstanceVariables.java
            JVMDemo01.java
            JVMDemo02.java
            NestedSwitchCase.java
            NullExample.java
            NullReferenceVariable.java
            Number.java
            OutOfMemoryException.java
            ShutDownHook.java
            SortingInJava.java
            SortSubarray.java
            SortUsingCollections.java
            StaticVsNonStaticMethods.java
            StrictMathLog.java
            StringBufferAppendCodePoint01.java
            StringBuilderAppend01.java
            TreeSetComparator.java
            UnderscoreAs_Variable.java
            UnderscoreInNumeric.java
            VariablesScope01.java
            VariablesScope02.java
            WideningPrimitiveConversion.java
          collections_33
            AbstractCollectionExample.java
            AbstractListExample.java
            AbstractQueueExample.java
            AbstractSetExample.java
            ArrayBlockingQueueExample.java
            ArrayDequeExample.java
            ArrayListExample.java
            ArrayListSynchronization.java
            ConcurrentLinkedDequeExample.java
            ConcurrentLinkedQueueExample.java
            CopyOnWriteArrayListExample.java
            CopyOnWriteArraySetExample.java
            DictionaryExample.java
            EnumerationExample.java
            EnumSetExample.java
            HashMapExample.java
            HashSetExample.java
            HashSetMerge.java
            HashtableExample.java
            IdentityHashMapExample.java
            ImmutableListEample.java
            IterableToCollectionConversion.java
            IteratorExample.java
            LinkedBlockingDequeExample.java
            LinkedBlockingQueueExample.java
            LinkedHashMapExample.java
            LinkedHashSetExample.java
            LinkedListExample.java
            LinkedTransferQueueExample.java
            ListIteratorExample.java
            SortedMapExample.java
            StackExample.java
            WeakHashMapExample.java
          concurrent_1
            ConcurrentSemaphore.java
          constructors_2
            CopyConstructor.java
            PrivateConstructors.java
          exceptionhandling_3
            ChainedExceptions.java
            OutOfMemoryErrorException.java
            PrintException.java
          filehandling_1
            RemoveDuplicates.java
          inheritance_8
            AccessingGrandparentMember.java
            Inheritance01.java
            Inheritance02.java
            ObjectSerializationInInheritance.java
            OverloadingInInheritance.java
            OverridePrivateMethods.java
            ParentChildHavingSameDataMember.java
            RestrictiveAccessDerivedClass.java
          input_8
            output_8
              ByteStream.java
              CharacterStream.java
              CommandLineArguments.java
              DoubleStreamExample01.java
              DoubleStreamExample02.java
              ScannerClass.java
              ScannerNextChar.java
              ScannerVsBufferReader.java
          interfaces_2
            NestedClasses.java
            NestedInterface.java
          java8_39
            demo_4
              ConsumerDemo.java
              ForEachDemo.java
              PredicateDemo.java
              SupplierDemo.java
            example_6
              Book.java
              BookDAO.java
              BookService.java
              DataBase.java
              Employee.java
              TaxService.java
            exception_handling_2
              CheckedExceptionHandlerConsumer.java
              ExceptionHandlingExample.java
            java8_4
              Employee.java
              EmployeeDataBase.java
              Java8MethodCheatSheet.java
              Project.java
            map_reduce_3
              Employee.java
              EmployeeDatabase.java
              MapReduceExample.java
            mapVsflatMap_3
              Customer.java
              EkartDataBase.java
              MapVsFlatMap.java
            Optional_3
              Customer.java
              EkartDataBase.java
              OptionalDemo.java
            parralel_stream_1
              ParallelStreamExample.java
            qa_2
              Java8CommonProgrammingQA.java
              Student.java
            sort_2
              SortListDemo.java
              SortMapDemo.java
            stream_3
              BiConsumerExample.java
              BiFunctionExample.java
              BiPredicateExample.java
            CalculatorImpl.java
            EvenAndOddPrinter.java
            EvenAndOddPrinterBy2Threads.java
            EvenAndOddPrinterByES.java
            MyFunctionalInterface.java
            NthHighestSalaryDemo.java
          keywords_5
            ReferenceFinalVariable.java
            StaticBlocks.java
            StaticMethod.java
            StrictfpKeyword.java
            TransientKeyword.java
          methods_5
            DeepCopy.java
            FillInStackTraceMethod.java
            PassByValue.java
            ReturnListObjectClass.java
            ShallowCopy.java
          mixed_89
            DynamicProgramming_28
              CoinChange.java
              editDistance.java
              editDistanceOptimized.java
              eggDroppingPuzzle.java
              equalSumSubset.java
              findPathExistence.java
              getMinimumSquares.java
              integerPartition.java
              KnapSack.java
              knapsack01.java
              largestNumberWithKSwaps.java
              lcsReeatedKtimes.java
              longestPallindromicSubsequence.java
              longestValidParanthesis.java
              lpsString.java
              maximumCut.java
              maxPath.java
              maxSumByRemovingOneEle.java
              minimumCostPath.java
              n_stairs.java
              ncr.java
              numberOfCoins.java
              numberOfUniqueWays.java
              optimalGameStartegy.java
              pallindromicPartition.java
              playerWithMaxScore.java
              PrintingLCS.java
              stepsByKnight.java
            AddTwoNumbersRepresentedByLinkedList.java
            ArrayListToArray.java
            ArraySort.java
            BinarySearchTreeImpl.java
            BubbleSort.java
            BucketSort.java
            CheckNumberInString.java
            CollectionSort.java
            ConvertArrayListToStringArray.java
            ConvertCollectionToSynchronizedCollection.java
            ConvertLowerToUpperCase.java
            CountCharactersInFile.java
            CountingSort.java
            CreateDeadlockBetweenTwoThreads.java
            FindDuplicateCharacter.java
            FindMiddleIndex.java
            Hashcode_Equals.java
            InsertionSort.java
            LaunchingExternalApps.java
            LCM_GCD.java
            LeadersInArray.java
            LinkedListCheckCyclic.java
            LinkedListCheckPalindrome.java
            LinkedListFindMiddleNode.java
            LinkedListFindNodeFromEnd.java
            LinkListSort.java
            LongestPalindromeSubstring.java
            LongestSubstring.java
            MaximalSubarray.java
            MaxTwoNumbersInArrays.java
            MergeSort.java
            MissingNumber_01.java
            MissingNumber_02.java
            MostRepeatedWord.java
            MoveZerosInArrays.java
            PairSum.java
            PairsWithGivenSum.java
            Permutation.java
            PrintAllSubstring.java
            PrintEvenOddUsingThread.java
            ProducerConsumerWaitNotify.java
            QuickSort.java
            RandomNumberGenerator.java
            RemoveCharacter.java
            RemoveCharactersFromString.java
            RemoveDuplicate.java
            RemoveDuplicateInArraylist.java
            ReverseWordInString.java
            SelectionSort.java
            SingletonClass.java
            SingletonClassMain.java
            SinglyLinkedListReverse.java
            SortATextFile.java
            SquarerootOfNumber.java
            StackSort.java
            StringReverse.java
            StringRotation.java
            StringSwap.java
            SumOfPrimeNumbers.java
            UserDefinedException.java
            UserDefinedExceptionMain.java
          multithreading_16
            CallableExample.java
            CountDownLatchExample.java
            DaemonThread.java
            InterThreadCommunication.java
            JoinExample.java
            JoinMethod.java
            MultithreadingUsingRunnable.java
            MultithreadingUsingThread.java
            RuntimeClass.java
            SemaphoreMethod.java
            SleepExample.java
            StartExample.java
            ThreadNaming.java
            ThreadPools.java
            ThreadPriority.java
            YieldExample.java
          oopsconcepts_31
            Aggregation.java
            Association.java
            ClassesAndObjects.java
            Composition.java
            CovariantReturnTypes.java
            CreateObjectsUsingClone.java
            CreateObjectsUsingDeserialization.java
            CreateObjectsUsingNew.java
            CreateObjectsUsingNewInstance.java
            DynamicBinding.java
            Finalize.java
            InstanceVariableHiding.java
            JavaLangObject.java
            ObjectCreationOfInheritedClass.java
            OverloadingTest.java
            OverloadMain.java
            OverrideStaticMethods.java
            Overriding01.java
            OverridingEquals.java
            OverridingExceptionHandling.java
            OverridingToString.java
            ReflectionExample.java
            RuntimePolymorphism.java
            StaticBinding.java
            StaticClass.java
            SwapObjectsUsingWrapperClass.java
            thisAsMethodParameter.java
            thisToInvokeCurrentClassConstructor.java
            thisToInvokeCurrentClassMethod.java
            thisToReferCurrentClassInstanceVariables.java
            thisToReturnCurrentClassInstance.java
          operators_2
            AdditionAndConcatenation.java
            AutoboxedIntegerObjects.java
          strings_27
            CharactersSearch.java
            CheckAlphabetsInString.java
            CompareStrings.java
            IntegerToStringConversions.java
            ListExample01.java
            ListRemoveIf.java
            ListUsingLambdas.java
            ListUsingRemoveAll.java
            ReadTextFile.java
            RemoveLeadingZeros.java
            SplitMethod.java
            StringBufferAppendCodePoint.java
            StringBufferDeleteCharAt.java
            StringBufferMethods.java
            StringBuilderAndStringBufferClass.java
            StringBuilderAndStringBufferClass02.java
            StringBuilderAndStringBufferClass03.java
            StringCompare.java
            StringContainsAlphabets.java
            StringContainsAlphabetsRegx.java
            StringJoinerClass.java
            StringMethods.java
            StringsToIntegerConversions.java
            StringTokenizerClass.java
            StringToLowerCase.java
            SwapTwoStrings.java
            ToStringMethod.java
          wrapperclasses_2
            NumberClass.java
            PrimitiveWrapperClasse.java
```

## Package index

Use this table to jump directly to a package directory. The class names and nested folders are all shown in the mind map above.

| Java package | Classes | Repository folder |
|---|---:|---|
| `com.sid.algorithm.backtracking` | 1 | [Open package](src/main/java/com/sid/algorithm/backtracking/) |
| `com.sid.algorithm.dynamic_programming` | 2 | [Open package](src/main/java/com/sid/algorithm/dynamic_programming/) |
| `com.sid.algorithm.graph` | 1 | [Open package](src/main/java/com/sid/algorithm/graph/) |
| `com.sid.algorithm.greedy` | 1 | [Open package](src/main/java/com/sid/algorithm/greedy/) |
| `com.sid.algorithm.recursion` | 1 | [Open package](src/main/java/com/sid/algorithm/recursion/) |
| `com.sid.algorithm.security.encryption_decryption` | 6 | [Open package](src/main/java/com/sid/algorithm/security/encryption_decryption/) |
| `com.sid.algorithm.sliding_window` | 1 | [Open package](src/main/java/com/sid/algorithm/sliding_window/) |
| `com.sid.algorithm.two_pointers` | 1 | [Open package](src/main/java/com/sid/algorithm/two_pointers/) |
| `com.sid.basic_programs` | 26 | [Open package](src/main/java/com/sid/basic_programs/) |
| `com.sid.collection_framework.array` | 16 | [Open package](src/main/java/com/sid/collection_framework/array/) |
| `com.sid.collection_framework.iteration` | 1 | [Open package](src/main/java/com/sid/collection_framework/iteration/) |
| `com.sid.collection_framework.list` | 14 | [Open package](src/main/java/com/sid/collection_framework/list/) |
| `com.sid.collection_framework.map` | 11 | [Open package](src/main/java/com/sid/collection_framework/map/) |
| `com.sid.collection_framework.queue` | 2 | [Open package](src/main/java/com/sid/collection_framework/queue/) |
| `com.sid.collection_framework.set` | 2 | [Open package](src/main/java/com/sid/collection_framework/set/) |
| `com.sid.collection_framework.utility` | 1 | [Open package](src/main/java/com/sid/collection_framework/utility/) |
| `com.sid.common.model` | 2 | [Open package](src/main/java/com/sid/common/model/) |
| `com.sid.comparable_and_comparator` | 1 | [Open package](src/main/java/com/sid/comparable_and_comparator/) |
| `com.sid.conversions` | 30 | [Open package](src/main/java/com/sid/conversions/) |
| `com.sid.data_structure.graph` | 1 | [Open package](src/main/java/com/sid/data_structure/graph/) |
| `com.sid.data_structure.linkedlist` | 1 | [Open package](src/main/java/com/sid/data_structure/linkedlist/) |
| `com.sid.data_structure.queue` | 6 | [Open package](src/main/java/com/sid/data_structure/queue/) |
| `com.sid.data_structure.searching` | 5 | [Open package](src/main/java/com/sid/data_structure/searching/) |
| `com.sid.data_structure.sorting` | 9 | [Open package](src/main/java/com/sid/data_structure/sorting/) |
| `com.sid.data_structure.stack` | 1 | [Open package](src/main/java/com/sid/data_structure/stack/) |
| `com.sid.data_structure.tree` | 1 | [Open package](src/main/java/com/sid/data_structure/tree/) |
| `com.sid.database_operations` | 10 | [Open package](src/main/java/com/sid/database_operations/) |
| `com.sid.date_operations` | 26 | [Open package](src/main/java/com/sid/date_operations/) |
| `com.sid.design_pattern.creational_pattern.singleton` | 2 | [Open package](src/main/java/com/sid/design_pattern/creational_pattern/singleton/) |
| `com.sid.enum_operations` | 4 | [Open package](src/main/java/com/sid/enum_operations/) |
| `com.sid.external_librabry.apache_common_lang3.array_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/array_utils/) |
| `com.sid.external_librabry.apache_common_lang3.class_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/class_utils/) |
| `com.sid.external_librabry.apache_common_lang3.date_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/date_utils/) |
| `com.sid.external_librabry.apache_common_lang3.enum_utils` | 2 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/enum_utils/) |
| `com.sid.external_librabry.apache_common_lang3.multiple_return_value` | 7 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/multiple_return_value/) |
| `com.sid.external_librabry.apache_common_lang3.number_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/number_utils/) |
| `com.sid.external_librabry.apache_common_lang3.object_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/object_utils/) |
| `com.sid.external_librabry.apache_common_lang3.random_string_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/random_string_utils/) |
| `com.sid.external_librabry.apache_common_lang3.string_utils` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/string_utils/) |
| `com.sid.external_librabry.apache_common_lang3.validate` | 1 | [Open package](src/main/java/com/sid/external_librabry/apache_common_lang3/validate/) |
| `com.sid.file_handling` | 2 | [Open package](src/main/java/com/sid/file_handling/) |
| `com.sid.find_output` | 8 | [Open package](src/main/java/com/sid/find_output/) |
| `com.sid.generators` | 2 | [Open package](src/main/java/com/sid/generators/) |
| `com.sid.hackerrank` | 18 | [Open package](src/main/java/com/sid/hackerrank/) |
| `com.sid.interview_questions` | 63 | [Open package](src/main/java/com/sid/interview_questions/) |
| `com.sid.java_basic_concepts.string` | 21 | [Open package](src/main/java/com/sid/java_basic_concepts/string/) |
| `com.sid.java17.features.api` | 1 | [Open package](src/main/java/com/sid/java17/features/api/) |
| `com.sid.java17.features.collections` | 1 | [Open package](src/main/java/com/sid/java17/features/collections/) |
| `com.sid.java17.features.concurrency` | 1 | [Open package](src/main/java/com/sid/java17/features/concurrency/) |
| `com.sid.java17.features.language` | 5 | [Open package](src/main/java/com/sid/java17/features/language/) |
| `com.sid.java17.features.streams` | 1 | [Open package](src/main/java/com/sid/java17/features/streams/) |
| `com.sid.java21.features` | 20 | [Open package](src/main/java/com/sid/java21/features/) |
| `com.sid.java8.features.collectors` | 1 | [Open package](src/main/java/com/sid/java8/features/collectors/) |
| `com.sid.java8.features.completablefuture` | 1 | [Open package](src/main/java/com/sid/java8/features/completablefuture/) |
| `com.sid.java8.features.datetime` | 12 | [Open package](src/main/java/com/sid/java8/features/datetime/) |
| `com.sid.java8.features.defaultmethods` | 2 | [Open package](src/main/java/com/sid/java8/features/defaultmethods/) |
| `com.sid.java8.features.functionalinterface` | 7 | [Open package](src/main/java/com/sid/java8/features/functionalinterface/) |
| `com.sid.java8.features.lambda` | 4 | [Open package](src/main/java/com/sid/java8/features/lambda/) |
| `com.sid.java8.features.methodreference` | 2 | [Open package](src/main/java/com/sid/java8/features/methodreference/) |
| `com.sid.java8.features.optional` | 13 | [Open package](src/main/java/com/sid/java8/features/optional/) |
| `com.sid.java8.features.parallelstreams` | 1 | [Open package](src/main/java/com/sid/java8/features/parallelstreams/) |
| `com.sid.java8.features.stream` | 9 | [Open package](src/main/java/com/sid/java8/features/stream/) |
| `com.sid.java8.features.stream.basics` | 47 | [Open package](src/main/java/com/sid/java8/features/stream/basics/) |
| `com.sid.leetcode.easy` | 12 | [Open package](src/main/java/com/sid/leetcode/easy/) |
| `com.sid.leetcode.hard` | 11 | [Open package](src/main/java/com/sid/leetcode/hard/) |
| `com.sid.leetcode.medium` | 30 | [Open package](src/main/java/com/sid/leetcode/medium/) |
| `com.sid.multithreading.basics` | 7 | [Open package](src/main/java/com/sid/multithreading/basics/) |
| `com.sid.multithreading.concurrentcollections` | 1 | [Open package](src/main/java/com/sid/multithreading/concurrentcollections/) |
| `com.sid.multithreading.coordination` | 5 | [Open package](src/main/java/com/sid/multithreading/coordination/) |
| `com.sid.multithreading.executors` | 4 | [Open package](src/main/java/com/sid/multithreading/executors/) |
| `com.sid.multithreading.forkjoin` | 1 | [Open package](src/main/java/com/sid/multithreading/forkjoin/) |
| `com.sid.multithreading.futures` | 5 | [Open package](src/main/java/com/sid/multithreading/futures/) |
| `com.sid.multithreading.locks` | 5 | [Open package](src/main/java/com/sid/multithreading/locks/) |
| `com.sid.multithreading.synchronization` | 6 | [Open package](src/main/java/com/sid/multithreading/synchronization/) |
| `com.sid.multithreading.virtualthreads` | 2 | [Open package](src/main/java/com/sid/multithreading/virtualthreads/) |
| `com.sid.patterns` | 7 | [Open package](src/main/java/com/sid/patterns/) |
| `com.sid.regular_expressions` | 16 | [Open package](src/main/java/com/sid/regular_expressions/) |
| `com.sid.solid_principles.dip` | 4 | [Open package](src/main/java/com/sid/solid_principles/dip/) |
| `com.sid.solid_principles.isp` | 5 | [Open package](src/main/java/com/sid/solid_principles/isp/) |
| `com.sid.solid_principles.lsp` | 4 | [Open package](src/main/java/com/sid/solid_principles/lsp/) |
| `com.sid.solid_principles.lsp.solution` | 5 | [Open package](src/main/java/com/sid/solid_principles/lsp/solution/) |
| `com.sid.solid_principles.ocp` | 4 | [Open package](src/main/java/com/sid/solid_principles/ocp/) |
| `com.sid.solid_principles.srp` | 4 | [Open package](src/main/java/com/sid/solid_principles/srp/) |
| `com.sid.string_operations` | 9 | [Open package](src/main/java/com/sid/string_operations/) |
| `com.sid.switch_case` | 4 | [Open package](src/main/java/com/sid/switch_case/) |
| `com.sid.tricky_programs` | 40 | [Open package](src/main/java/com/sid/tricky_programs/) |
| `com.sid.utility` | 7 | [Open package](src/main/java/com/sid/utility/) |
| `org.references.arrays` | 19 | [Open package](src/main/java/org/references/arrays/) |
| `org.references.basics` | 36 | [Open package](src/main/java/org/references/basics/) |
| `org.references.collections` | 33 | [Open package](src/main/java/org/references/collections/) |
| `org.references.concurrent` | 1 | [Open package](src/main/java/org/references/concurrent/) |
| `org.references.constructors` | 2 | [Open package](src/main/java/org/references/constructors/) |
| `org.references.exceptionhandling` | 3 | [Open package](src/main/java/org/references/exceptionhandling/) |
| `org.references.filehandling` | 1 | [Open package](src/main/java/org/references/filehandling/) |
| `org.references.inheritance` | 8 | [Open package](src/main/java/org/references/inheritance/) |
| `org.references.input.output` | 8 | [Open package](src/main/java/org/references/input/output/) |
| `org.references.interfaces` | 2 | [Open package](src/main/java/org/references/interfaces/) |
| `org.references.java8` | 6 | [Open package](src/main/java/org/references/java8/) |
| `org.references.java8.demo` | 4 | [Open package](src/main/java/org/references/java8/demo/) |
| `org.references.java8.example` | 6 | [Open package](src/main/java/org/references/java8/example/) |
| `org.references.java8.exception_handling` | 2 | [Open package](src/main/java/org/references/java8/exception_handling/) |
| `org.references.java8.java8` | 4 | [Open package](src/main/java/org/references/java8/java8/) |
| `org.references.java8.map_reduce` | 3 | [Open package](src/main/java/org/references/java8/map_reduce/) |
| `org.references.java8.mapVsflatMap` | 3 | [Open package](src/main/java/org/references/java8/mapVsflatMap/) |
| `org.references.java8.Optional` | 3 | [Open package](src/main/java/org/references/java8/Optional/) |
| `org.references.java8.parralel_stream` | 1 | [Open package](src/main/java/org/references/java8/parralel_stream/) |
| `org.references.java8.qa` | 2 | [Open package](src/main/java/org/references/java8/qa/) |
| `org.references.java8.sort` | 2 | [Open package](src/main/java/org/references/java8/sort/) |
| `org.references.java8.stream` | 3 | [Open package](src/main/java/org/references/java8/stream/) |
| `org.references.keywords` | 5 | [Open package](src/main/java/org/references/keywords/) |
| `org.references.methods` | 5 | [Open package](src/main/java/org/references/methods/) |
| `org.references.mixed` | 61 | [Open package](src/main/java/org/references/mixed/) |
| `org.references.mixed.DynamicProgramming` | 28 | [Open package](src/main/java/org/references/mixed/DynamicProgramming/) |
| `org.references.multithreading` | 16 | [Open package](src/main/java/org/references/multithreading/) |
| `org.references.oopsconcepts` | 31 | [Open package](src/main/java/org/references/oopsconcepts/) |
| `org.references.operators` | 2 | [Open package](src/main/java/org/references/operators/) |
| `org.references.strings` | 27 | [Open package](src/main/java/org/references/strings/) |
| `org.references.wrapperclasses` | 2 | [Open package](src/main/java/org/references/wrapperclasses/) |

## Supporting project files

**Build configuration:** [pom.xml](pom.xml)

**Repository overview:** [README.md](README.md)

**Resources under `src/main/resources`:**

- [ReadMe1.txt](src/main/resources/ReadMe1.txt)
- [ReadMe2.txt](src/main/resources/ReadMe2.txt)
- [ReadMe3.txt](src/main/resources/ReadMe3.txt)
- [ReadMe4.txt](src/main/resources/ReadMe4.txt)
- [ReadMe5.txt](src/main/resources/ReadMe5.txt)
- [ReadMe6.txt](src/main/resources/ReadMe6.txt)
- [ReadMe7.txt](src/main/resources/ReadMe7.txt)
- [ReadMe8.txt](src/main/resources/ReadMe8.txt)

**Additional Markdown/text references inside the Java source tree:**

- [README.md](src/main/java/org/references/java8/README.md)
- [readme.md](src/main/java/org/references/java8/mapVsflatMap/readme.md)


## How to use this map

1. Start at `Java-Core_Java` and choose a top-level source namespace (`com` or `org`).
2. Follow the package folders to the topic you want to study.
3. Open the class shown at the leaf node in the mind map.
4. Use the package index to navigate directly to the corresponding GitHub folder.

**Maintenance:** regenerate this file whenever new Java classes or package folders are added, so the diagram remains aligned with the repository.
